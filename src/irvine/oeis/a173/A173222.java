package irvine.oeis.a173;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A173222 Column 1 of triangle A173220.
 * @author Gregory Morse
 */
public class A173222 extends TriangleSelector {

  /** Construct the sequence. */
  public A173222() {
    super(0, new A173220(), 0, n -> new int[] {n + 1, 1});
  }
}
