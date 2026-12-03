package irvine.oeis.a173;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A173221 Column 0 of triangle A173220.
 * @author Gregory Morse
 */
public class A173221 extends TriangleSelector {

  /** Construct the sequence. */
  public A173221() {
    super(0, new A173220(), 0, n -> new int[] {n, 0});
  }
}
