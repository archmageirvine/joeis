package irvine.oeis.a257;

import irvine.oeis.array.CheckerboardSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257268 Number of (n+2)X(3+2) 0..2 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum or central row sum equal to the central column sum.
 * @author Gregory Morse
 */
public class A257268 extends ArraySelector {

  /** Construct the sequence. */
  public A257268() {
    super(1, new CheckerboardSums(3, false, true), 1, n -> new int[] {n, 3});
  }
}
