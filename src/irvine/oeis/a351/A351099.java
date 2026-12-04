package irvine.oeis.a351;

import java.util.Collections;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.PrimorialBase;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351099 Composite numbers k such that the maximum digit value in primorial base expansion of the arithmetic derivative of k is not larger than the maximum exponent in the prime factorization of k.
 * @author Gregory Morse
 */
public class A351099 extends FilterSequence {

  /** Construct the sequence. */
  public A351099() {
    super(1, new A000027(), A351099::accept);
  }

  private static boolean accept(final Z n) {
    final FactorSequence factors = Jaguar.factor(n);
    return factors.bigOmega() > 1 && Collections.max(PrimorialBase.primorialBaseList(factors.arithmeticDerivative())).compareTo(Z.valueOf(factors.maxExponent())) <= 0;
  }
}
