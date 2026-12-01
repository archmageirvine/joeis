package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113367 Column 2 of triangle A113365, also equals column 1 of A113340^6.
 * @author Gregory Morse
 */
public class A113367 extends TriangleSelector {

  /** Construct the sequence. */
  public A113367() {
    super(0, new A113365(), 0, n -> new int[] {n + 2, 2});
  }
}
