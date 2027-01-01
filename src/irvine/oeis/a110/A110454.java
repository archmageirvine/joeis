package irvine.oeis.a110;

import irvine.math.partition.DistinctPartsPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A110454 Largest composite number obtained by concatenation of parts of a distinct partition of n, or 0 if no such number exist.
 * @author Gregory Morse
 */
public class A110454 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    return DistinctPartsPartition.iterate(++mN, Z.ZERO, (best, p) -> {
      final Permutation perm = new Permutation(p, true);
      int[] parts;
      Z max = best;
      while ((parts = perm.next()) != null) {
        final StringBuilder sb = new StringBuilder();
        for (final int part : parts) {
          sb.append(part);
        }
        final Z value = new Z(sb.toString());
        if (value.compareTo(Z.FOUR) > 0 && value.compareTo(max) > 0 && !value.isProbablePrime()) {
          max = value;
        }
      }
      return max;
    });
  }
}
