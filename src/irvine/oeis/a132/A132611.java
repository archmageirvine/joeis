package irvine.oeis.a132;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A132611 Column 0 of triangle A132610.
 * @author Gregory Morse
 */
public class A132611 extends TriangleSelector {

  /** Construct the sequence. */
  public A132611() {
    super(0, new A132610(), 0, n -> new int[] {n, 0});
  }
}
