package irvine.oeis.a327;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.PartDivisorPartitions;
import irvine.oeis.Sequence0;

/**
 * A327778 Number of integer partitions of n whose LCM is a multiple of n.
 * @author Gregory Morse
 */
public class A327778 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    final FactorSequence fs = Jaguar.factor(mN);
    final Z[] primes = fs.toZArray();
    final int[] powers = new int[primes.length];
    for (int k = 0; k < powers.length; ++k) {
      powers[k] = primes[k].pow(fs.getExponent(primes[k])).intValueExact();
      if (powers[k] == mN) {
        return Z.ONE;
      }
    }
    // Each full prime power must divide at least one part.
    Z sum = Functions.PARTITIONS.z(mN);
    final Z[] counts = new Z[mN + 1];
    for (int mask = 1; mask < 1 << powers.length; ++mask) {
      Arrays.fill(counts, Z.ONE);
      for (int j = 2; j <= mN; ++j) {
        int k = 0;
        while (k < powers.length && ((mask & (1 << k)) == 0 || j % powers[k] != 0)) {
          ++k;
        }
        if (k == powers.length) {
          PartDivisorPartitions.addUnrestricted(counts, j);
        }
      }
      sum = (Integer.bitCount(mask) & 1) == 0 ? sum.add(counts[mN]) : sum.subtract(counts[mN]);
    }
    return sum;
  }
}
