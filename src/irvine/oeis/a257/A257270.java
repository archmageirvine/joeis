package irvine.oeis.a257;

import irvine.oeis.array.CheckerboardSums;

/**
 * A257270 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum or central row sum equal to the central column sum.
 * @author Gregory Morse
 */
public class A257270 extends CheckerboardSums {

  /** Construct the sequence. */
  public A257270() {
    super(3, false, true);
  }
}
