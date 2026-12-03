package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113096 Number of 4-tournament sequences of length n with initial term 1.
 * @author Gregory Morse
 */
public class A113096 extends TriangleSelector {

  /** Construct the sequence. */
  public A113096() {
    super(0, new A113095(), 0, n -> new int[] {n, 0});
  }
}
