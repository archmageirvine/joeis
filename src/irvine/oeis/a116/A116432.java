package irvine.oeis.a116;

import irvine.factor.prime.AlmostPrimeCount;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A116432 The number of n-almost primes less than or equal to e^n, starting with a(0)=1.
 * @author Gregory Morse
 */
public class A116432 extends LambdaSequence {

  /** Construct the sequence. */
  public A116432() {
    super(0, n -> n == 0 ? Z.ONE : AlmostPrimeCount.count(CR.valueOf(n).exp().floor(), n.intValue()));
  }
}
