package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113098 Number of 4-tournament sequences of length n with initial term 2.
 * @author Gregory Morse
 */
public class A113098 extends TriangleSelector {

  /** Construct the sequence. */
  public A113098() {
    super(0, new A113097(), 0, n -> new int[] {n, 0});
  }
}
