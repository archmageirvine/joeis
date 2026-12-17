package irvine.oeis.a257;

import irvine.oeis.array.CheckerboardSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257381 Number of (n+2)X(2+2) 0..2 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum or central row sum less than the central column sum.
 * @author Gregory Morse
 */
public class A257381 extends ArraySelector {

  /** Construct the sequence. */
  public A257381() {
    super(1, new CheckerboardSums(3, true, false), 1, n -> new int[] {n, 2});
  }
}
