package irvine.oeis.a335;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A335452 Number of separations (Carlitz compositions or anti-runs) of the prime indices of n.
 * @author Gregory Morse
 */
public class A335452 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    final FactorSequence fs = Jaguar.factor(++mN);
    Z[] row = {Z.ONE};
    for (final Z p : fs.toZArray()) {
      // Inclusion-exclusion over bonds joining identical letters.
      final int e = fs.getExponent(p);
      final Z[] next = new Z[row.length + e];
      Arrays.fill(next, Z.ZERO);
      for (int k = 1; k <= e; ++k) {
        final Z ways = Binomial.binomial(e - 1, k - 1);
        for (int j = 0; j < row.length; ++j) {
          final Z t = row[j].multiply(ways).multiply(Binomial.binomial(j + k, k));
          next[j + k] = ((e - k) & 1) == 0 ? next[j + k].add(t) : next[j + k].subtract(t);
        }
      }
      row = next;
    }
    return Arrays.stream(row).reduce(Z.ZERO, Z::add);
  }
}
