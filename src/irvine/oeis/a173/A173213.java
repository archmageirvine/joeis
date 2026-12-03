package irvine.oeis.a173;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A173213 Column 2 of triangle A173210.
 * @author Gregory Morse
 */
public class A173213 extends TriangleSelector {

  /** Construct the sequence. */
  public A173213() {
    super(0, new A173210(), 0, n -> new int[] {n + 2, 2});
  }
}
