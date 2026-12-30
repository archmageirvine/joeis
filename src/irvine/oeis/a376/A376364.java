package irvine.oeis.a376;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.math.z.Z;
import irvine.oeis.a000.A000027;
import irvine.oeis.transform.RestrictedPrimeExponentSequence;

/**
 * A376364 The number of unitary divisors that are cubes of primes applied to the cubefull numbers.
 * @author Gregory Morse
 */
public class A376364 extends RestrictedPrimeExponentSequence {

  /** Construct the sequence. */
  public A376364() {
    super(1, new A000027().skip(2));
  }

  @Override
  public Z next() {
    return Z.valueOf(PowerfulNumberUtils.countExponents(super.next(), e -> e == 3));
  }
}
