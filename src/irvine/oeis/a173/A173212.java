package irvine.oeis.a173;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A173212 Column 1 of triangle A173210.
 * @author Gregory Morse
 */
public class A173212 extends TriangleSelector {

  /** Construct the sequence. */
  public A173212() {
    super(0, new A173210(), 0, n -> new int[] {n + 1, 1});
  }
}
