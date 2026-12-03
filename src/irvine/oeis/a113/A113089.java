package irvine.oeis.a113;

import irvine.oeis.triangle.TriangleSelector;

/**
 * A113089 Number of 3-tournament sequences of length n with initial term 2.
 * @author Gregory Morse
 */
public class A113089 extends TriangleSelector {

  /** Construct the sequence. */
  public A113089() {
    super(0, new A113088(), 0, n -> new int[] {n, 0});
  }
}
