package irvine.oeis.a395;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.PrimeCountSieve;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.a276.A276085;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A395057 a(n) = A241917(A276085(n)).
 * @author Gregory Morse
 */
public class A395057 extends SimpleTransformSequence {

  private static Z gap(final Z n) {
    if (n.isOne()) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    Arrays.sort(primes);
    final Z top = primes[primes.length - 1];
    if (fs.getExponent(top) > 1) {
      return Z.ZERO;
    }
    final long first = PrimeCountSieve.count(top.longValueExact());
    return Z.valueOf(primes.length == 1 ? first : first - PrimeCountSieve.count(primes[primes.length - 2].longValueExact()));
  }

  /** Construct the sequence. */
  public A395057() {
    super(2, new A276085().skip(1), A395057::gap);
  }
}
