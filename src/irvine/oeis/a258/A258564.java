package irvine.oeis.a258;

import irvine.oeis.array.CheckerboardSums;

/**
 * A258564 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with no 3x3 subblock diagonal sum equal to the antidiagonal sum or central row sum equal to the central column sum.
 * @author Gregory Morse
 */
public class A258564 extends CheckerboardSums {

  /** Construct the sequence. */
  public A258564() {
    super(3, true, true);
  }
}
