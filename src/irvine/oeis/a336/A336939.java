package irvine.oeis.a336;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;

/**
 * A336939 Irregular triangle read by rows where T(n,k) is the number of divisors d of n! with k prime factors (counting multiplicity), such that both d and n!/d have distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336939 extends A336870 {

  private final FactorSequence mFactorial = new FactorSequence();

  @Override
  protected int[] bounds(final int n) {
    mFactorial.merge(Jaguar.factor(Math.max(1, n)));
    return Arrays.stream(mFactorial.toZArray()).mapToInt(mFactorial::getExponent).sorted().toArray();
  }
}
