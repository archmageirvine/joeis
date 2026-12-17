package irvine.oeis.a258;

import irvine.oeis.array.CheckerboardSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258563 Number of (n+2)X(3+2) 0..2 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum or central row sum equal to the central column sum.
 * @author Gregory Morse
 */
public class A258563 extends ArraySelector {

  /** Construct the sequence. */
  public A258563() {
    super(1, new CheckerboardSums(3, true, true), 1, n -> new int[] {n, 3});
  }
}
