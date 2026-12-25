package irvine.oeis.a326;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326036 Number of uniform complete integer partitions of n.
 * @author Gregory Morse
 */
public class A326036 extends LambdaSequence {

  /** Construct the sequence. */
  public A326036() {
    super(0, A326036::count);
  }

  private static Z count(final long n) {
    if (n == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final long multiplicity = d.longValueExact();
      final DistinctPartsPartition parts = new DistinctPartsPartition(Math.toIntExact(n / multiplicity));
      int[] p;
      while ((p = parts.next()) != null) {
        Arrays.sort(p);
        long covered = 0;
        int k = 0;
        while (k < p.length && p[k] <= covered + 1) {
          covered += multiplicity * p[k++];
        }
        if (k == p.length) {
          total = total.add(1);
        }
      }
    }
    return total;
  }
}
