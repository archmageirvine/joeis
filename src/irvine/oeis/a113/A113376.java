package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113376 Column 1 of triangle A113374, also equals column 0 of A113381^4.
 * @author Gregory Morse
 */
public class A113376 extends TriangleSelector {

  /** Construct the sequence. */
  public A113376() {
    super(0, new A113374(), 0, n -> new int[] {n + 1, 1});
  }
}
