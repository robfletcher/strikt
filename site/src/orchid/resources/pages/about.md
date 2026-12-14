---
title: About Strikt
---

# About Strikt

This is a fork of Strikt, maintained by [Oleg Golberg](https://github.com/ogolberg) and published to Maven Central under the `gg.ole.strikt` group.
It is not affiliated with or endorsed by the original author.
The original project lives at [robfletcher/strikt](https://github.com/robfletcher/strikt) ([strikt.io](https://strikt.io/)).

Strikt was written by [Rob Fletcher](https://github.com/robfletcher) with contributions from:

{%- for contributor in data.contributors %}
* [{{ contributor.name }}]({{ contributor.link }})
{%- endfor %}

## License

Strikt is licensed under the [Apache License v2.0](https://www.apache.org/licenses/LICENSE-2.0.html).

## Contributing

Suggestions and contributions are welcome.

- **Issues**: You can discuss and raise issues with this fork on [GitHub](https://github.com/ogolberg/strikt/issues). Please do not report problems with `gg.ole.strikt` artifacts to the original project.

When submitting a pull request, please add yourself to the contributors section in [this yaml file](https://github.com/ogolberg/strikt/blob/main/site/src/orchid/resources/data.yml) so that you get proper credit in the project documentation.

## Acknowledgments

Strikt owes a lot to [AssertJ](https://joel-costigliola.github.io/assertj/).
It's a really good library if you want to write tests in Java!
