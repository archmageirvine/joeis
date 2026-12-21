package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A157413 Decimal expansion of Sum_{p = primes = A000040} 1/(p*2^p).
 * @author Gregory Morse
 */
public class A157413 extends RapidRationalSum {

  /** Construct the sequence. */
  public A157413() {
    super(0, 1, 1, k -> new Q(1, Functions.PRIME.z(k).shiftLeft(Functions.PRIME.l(k))));
  }
}
