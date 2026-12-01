package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113377 Column 2 of triangle A113374, also equals column 0 of A113381^7.
 * @author Gregory Morse
 */
public class A113377 extends TriangleSelector {

  /** Construct the sequence. */
  public A113377() {
    super(0, new A113374(), 0, n -> new int[] {n + 2, 2});
  }
}
