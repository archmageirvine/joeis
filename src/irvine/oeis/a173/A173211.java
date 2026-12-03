package irvine.oeis.a173;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A173211 Column 0 of triangle A173210.
 * @author Gregory Morse
 */
public class A173211 extends TriangleSelector {

  /** Construct the sequence. */
  public A173211() {
    super(0, new A173210(), 0, n -> new int[] {n, 0});
  }
}
