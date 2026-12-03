package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113995 Column 3 of triangle A113993, also equals column 0 of A113983^4.
 * @author Gregory Morse
 */
public class A113995 extends TriangleSelector {

  /** Construct the sequence. */
  public A113995() {
    super(0, new A113993(), 0, n -> new int[] {n + 3, 3});
  }
}
