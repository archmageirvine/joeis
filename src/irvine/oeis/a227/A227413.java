package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a135.PrimeCompositeRanks;

/**
 * A227413 a(1)=1, a(2n)=nthprime(a(n)), a(2n+1)=nthcomposite(a(n)), where nthprime = A000040, nthcomposite = A002808.
 * @author Gregory Morse
 */
public class A227413 extends CachedSequence {

  /** Construct the sequence. */
  public A227413() {
    super(1, (self, n) -> {
      if (n.isOne()) {
        return Z.ONE;
      }
      final long parent = self.a(n.divide2()).longValueExact();
      return Z.valueOf(n.isEven() ? PrimeCompositeRanks.prime(parent) : PrimeCompositeRanks.composite(parent));
    });
  }
}
