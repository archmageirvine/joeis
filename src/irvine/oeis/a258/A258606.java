package irvine.oeis.a258;

import irvine.oeis.array.CheckerboardSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A258606 Number of (n+2)X(2+2) 0..2 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum or central row sum less than the central column sum.
 * @author Gregory Morse
 */
public class A258606 extends ArraySelector {

  /** Construct the sequence. */
  public A258606() {
    super(1, new CheckerboardSums(3, false, false), 1, n -> new int[] {n, 2});
  }
}
