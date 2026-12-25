# AndroMDA 3.5-SNAPSHOT for Phoenix CTMS

Sources of [AndroMDA](https://sourceforge.net/projects/andromda/) 3.5-SNAPSHOT (trunk of the SourceForge project; the exact revision is not known), as used to build
[Phoenix CTMS](https://github.com/phoenixctms/ctsms). The AndroMDA jars in the `repository` folder of ctsms were built from this tree. Changes made for Phoenix CTMS are the
commits after the first one.

License: BSD, see [LICENSE.txt](LICENSE.txt). The original build notes are in [readme.txt](readme.txt).

## Building a single cartridge

The whole tree does not need to be built for a change of one cartridge. With a checkout of ctsms next to this one, a Maven settings file that names its `repository` folder as
repository and plugin repository resolves everything else:

```xml
<settings>
  <profiles>
    <profile>
      <id>ctsms-repository</id>
      <repositories>
        <repository>
          <id>ctsms-file-repo</id>
          <url>file:///path/to/ctsms/repository</url>
          <snapshots><enabled>true</enabled></snapshots>
        </repository>
      </repositories>
      <pluginRepositories>
        <pluginRepository>
          <id>ctsms-file-repo</id>
          <url>file:///path/to/ctsms/repository</url>
          <snapshots><enabled>true</enabled></snapshots>
        </pluginRepository>
      </pluginRepositories>
    </profile>
  </profiles>
  <activeProfiles>
    <activeProfile>ctsms-repository</activeProfile>
  </activeProfiles>
</settings>
```

```
cd cartridges/andromda-hibernate
mvn -s settings.xml -Dmaven.test.skip=true -Denforcer.skip=true package
```

`-Denforcer.skip=true` is needed with a current JDK (the build asks for a Java below 9). The jar is in `target`.
