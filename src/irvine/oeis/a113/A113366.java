package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113366 Column 1 of triangle A113365, also equals column 1 of A113340^4.
 * @author Gregory Morse
 */
public class A113366 extends TriangleSelector {

  /** Construct the sequence. */
  public A113366() {
    super(0, new A113365(), 0, n -> new int[] {n + 1, 1});
  }
}
