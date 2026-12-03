package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113085 Number of 3-tournament sequences of length n with initial term 1.
 * @author Gregory Morse
 */
public class A113085 extends TriangleSelector {

  /** Construct the sequence. */
  public A113085() {
    super(0, new A113084(), 0, n -> new int[] {n, 0});
  }
}
