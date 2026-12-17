package irvine.oeis.a257;

import irvine.oeis.array.CheckerboardSums;
import irvine.oeis.triangle.ArraySelector;

/**
 * A257266 Number of (n+2)X(1+2) 0..2 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum or central row sum equal to the central column sum.
 * @author Gregory Morse
 */
public class A257266 extends ArraySelector {

  /** Construct the sequence. */
  public A257266() {
    super(1, new CheckerboardSums(3, false, true), 1, n -> new int[] {n, 1});
  }
}
