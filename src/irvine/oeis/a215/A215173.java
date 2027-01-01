package irvine.oeis.a215;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.TwoParameterFormSequence;
import irvine.oeis.a264.A264046;

/**
 * A215173 Numbers k such that k and k+1 are both of the form p*q^3 where p and q are distinct primes.
 * @author Gregory Morse
 */
public class A215173 extends A264046 {

  /** Construct the sequence. */
  public A215173() {
    super(new TwoParameterFormSequence(1, 1, 1, (i, j) -> Functions.PRIME.z(i).multiply(Functions.PRIME.z(j).pow(3))) {
      @Override
      protected boolean accept(final long i, final long j, final Z n, final Z prev) {
        return i != j;
      }
    }, 1);
  }
}
