package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113996 Column 4 of triangle A113993, also equals column 0 of A113983^5.
 * @author Gregory Morse
 */
public class A113996 extends TriangleSelector {

  /** Construct the sequence. */
  public A113996() {
    super(0, new A113993(), 0, n -> new int[] {n + 4, 4});
  }
}
