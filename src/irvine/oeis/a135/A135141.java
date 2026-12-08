package irvine.oeis.a135;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A135141 a(1)=1, a(p_n)=2*a(n), a(c_n)=2*a(n)+1, where p_n = n-th prime, c_n = n-th composite number.
 * @author Gregory Morse
 */
public class A135141 extends CachedSequence {

  /** Construct the sequence. */
  public A135141() {
    this(new Fast());
  }

  private A135141(final Fast prime) {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final long label = n.longValueExact();
      final long count = PrimeCompositeRanks.primeCount(label);
      return prime.isPrime(label) ? self.a(count).multiply2() : self.a(label - count - 1).multiply2().add(1);
    });
  }
}
