package irvine.oeis.a381;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A381436 Irregular triangle read by rows where row k is the section-sum partition of the prime indices of n.
 * @author Gregory Morse
 */
public class A381436 extends HeinzWords {

  // The j-th section contains one copy of every part of multiplicity at least j.
  static Z[] sections(final int[] p) {
    final Z[] sums = new Z[p.length];
    Arrays.fill(sums, Z.ZERO);
    int size = 0;
    int j = 0;
    for (int k = 0; k < p.length; ++k) {
      if (k > 0 && p[k] != p[k - 1]) {
        j = 0;
      }
      sums[j] = sums[j].add(p[k]);
      size = Math.max(size, ++j);
    }
    return Arrays.copyOf(sums, size);
  }

  /** Construct the sequence. */
  public A381436() {
    super(1, A381436::sections);
  }
}
