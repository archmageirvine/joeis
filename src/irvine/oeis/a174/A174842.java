package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A174842 Irregular triangle T(i,n) giving the number of elements of Zp having multiplicative order di, the i-th divisor of p-1, where p is the n-th prime.
 * @author Gregory Morse
 */
public class A174842 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A174842() {
    super(1, 1, n -> map(divisors(Functions.PRIME.z(n).subtract(1)), Functions.PHI::z));
  }
}
