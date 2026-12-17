package irvine.oeis.a257;

import irvine.oeis.array.CheckerboardSums;

/**
 * A257385 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum or central row sum less than the central column sum.
 * @author Gregory Morse
 */
public class A257385 extends CheckerboardSums {

  /** Construct the sequence. */
  public A257385() {
    super(3, true, false);
  }
}
