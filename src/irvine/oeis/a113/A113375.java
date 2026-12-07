package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113375 Column 0 of triangle A113374, also equals column 0 of A113381.
 * @author Gregory Morse
 */
public class A113375 extends TriangleSelector {

  /** Construct the sequence. */
  public A113375() {
    super(0, new A113374(), 0, n -> new int[] {n, 0});
  }
}
