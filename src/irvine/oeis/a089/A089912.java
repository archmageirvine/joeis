package irvine.oeis.a089;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089912 a(n) gives sum of number of common unitary divisors of n and m, where m runs from 1 to n.
 * @author Gregory Morse
 */
public class A089912 extends LambdaSequence {

  // For each d unitary in n, count k = d*j with j coprime to d.
  // For the weighted sum with common unitary divisor 1, use inclusion-exclusion twice.
  protected A089912(final boolean weighted) {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        final Z[] primes = Jaguar.factor(d).toZArray();
        for (int mask = 0; mask < 1 << primes.length; ++mask) {
          Z step = d;
          for (int k = 0; k < primes.length; ++k) {
            if ((mask & (1 << k)) != 0) {
              step = step.multiply(primes[k]);
            }
          }
          final Z count = Z.valueOf(n).divide(step);
          final Z term = weighted ? step.multiply(count).multiply(count.add(1)).divide2() : count;
          sum = ((Integer.bitCount(mask) + (weighted ? primes.length : 0)) & 1) == 0 ? sum.add(term) : sum.subtract(term);
        }
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A089912() {
    this(false);
  }
}
