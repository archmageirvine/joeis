package irvine.oeis.a245;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;

/**
 * A245381 Primes p such that sum and product of decimal digits of p are both semiprimes.
 * @author Gregory Morse
 */
public class A245381 extends A245383 {

  /** Construct the sequence. */
  public A245381() {
    super(sum -> sum % 3 != 0 && Predicates.SEMIPRIME.is(sum));
  }

  @Override
  public Z next() {
    Z n;
    do {
      n = super.next();
    } while (!n.isProbablePrime());
    return n;
  }
}
