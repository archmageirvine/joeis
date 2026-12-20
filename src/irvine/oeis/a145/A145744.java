package irvine.oeis.a145;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a135.PrimeCompositeRanks;

/**
 * A145744 Primes p such that product of factorials of digits of p equals pi(p).
 * @author Georg Fischer
 */
public class A145744 extends Sequence1 {

  // The prime index must belong to the multiplicative closure of 2!, ..., 9!.
  private final TreeSet<Z> mIndices = new TreeSet<>();
  {
    mIndices.add(Z.ONE);
  }

  @Override
  public Z next() {
    while (true) {
      final Z index = mIndices.pollFirst();
      for (int d = 2; d <= 9; ++d) {
        mIndices.add(index.multiply(Functions.FACTORIAL.l(d)));
      }
      final Z p = Z.valueOf(PrimeCompositeRanks.prime(index.longValueExact()));
      Z prod = Z.ONE;
      for (final char c : p.toString().toCharArray()) {
        prod = prod.multiply(Functions.FACTORIAL.l(c - '0'));
      }
      if (prod.equals(index)) {
        return p;
      }
    }
  }
}
