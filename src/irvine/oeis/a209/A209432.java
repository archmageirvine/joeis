package irvine.oeis.a209;

import irvine.oeis.FilteredHeronianAreas;

/**
 * A209432 Area A of the triangles such that A and the sides are integers and there exists at least one square inscribed in the triangle whose sides are also integers.
 * @author Gregory Morse
 */
public class A209432 extends FilteredHeronianAreas {

  /** Construct the sequence. */
  public A209432() {
    super((a, b, c, s, area) -> 2 * area * a % (2 * area + a * a) == 0
      || 2 * area * b % (2 * area + b * b) == 0
      || 2 * area * c % (2 * area + c * c) == 0);
  }
}
