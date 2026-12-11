package irvine.oeis.a309;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.PartDivisorPartitions;
import irvine.oeis.Sequence1;

/**
 * A309837 Where records occur in A327642.
 * @author Gregory Morse
 */
public class A309837 extends Sequence1 {

  private int mN = -1;
  private Z mBest = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z[] divisors = mN == 0 ? new Z[0] : Jaguar.factor(mN).divisorsSorted();
      Z bound = Z.ONE;
      // Once the multiplicities of all non-unit parts are chosen, at
      // most one partition completes them with ones. Ignore the sum
      // condition to upper-bound the number of such choices.
      for (final Z divisor : divisors) {
        final int d = divisor.intValueExact();
        if (d > mN / d || bound.compareTo(mBest) > 0) {
          break;
        }
        if (d > 1) {
          bound = bound.multiply(1L + mN / d);
        }
      }
      if (bound.compareTo(mBest) > 0) {
        final Z[] counts = new Z[mN + 1];
        Arrays.fill(counts, Z.ONE);
        for (final Z divisor : divisors) {
          final int d = divisor.intValueExact();
          if (d > mN / d) {
            break;
          }
          if (d > 1) {
            PartDivisorPartitions.addUnrestricted(counts, d);
          }
        }
        if (counts[mN].compareTo(mBest) > 0) {
          mBest = counts[mN];
          return Z.valueOf(mN);
        }
      }
    }
  }
}
