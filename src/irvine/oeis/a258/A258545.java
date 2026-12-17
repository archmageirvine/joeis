package irvine.oeis.a258;

import irvine.oeis.array.CheckerboardSums;

/**
 * A258545 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with no 3x3 subblock diagonal sum less than the antidiagonal sum or central row sum equal to the central column sum.
 * @author Gregory Morse
 */
public class A258545 extends CheckerboardSums {

  /** Construct the sequence. */
  public A258545() {
    super(2, false, true);
  }
}
