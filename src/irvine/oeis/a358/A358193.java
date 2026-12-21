package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexRows;

/**
 * A358193 Denominator of the quotient of the prime indices of the n-th semiprime.
 * @author Gregory Morse
 */
public class A358193 extends PrimeIndexRows {

  /** Construct the sequence. */
  public A358193() {
    super(1, p -> p.length == 2 ? new int[] {p[0] / Functions.GCD.i(p[0], p[1])} : new int[0]);
  }
}
