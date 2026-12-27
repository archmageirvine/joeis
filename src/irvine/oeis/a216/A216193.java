package irvine.oeis.a216;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A216193 Number of inequivalent 5-variable monotone Boolean functions with n mincuts.
 * @author Georg Fischer, Gregory Morse
 */
public class A216193 extends FiniteSequence {

  private static void search(final int[] counts, final List<int[]> actions, final int family, final int start) {
    boolean canonical = true;
    for (final int[] images : actions) {
      int image = 0;
      for (int m = family; m != 0; m &= m - 1) {
        image |= 1 << images[Integer.numberOfTrailingZeros(m)];
      }
      if (image < family) {
        canonical = false;
        break;
      }
    }
    if (canonical) {
      ++counts[Integer.bitCount(family)];
    }
    for (int k = start; k < 31; ++k) {
      int m = family;
      while (m != 0 && (Integer.numberOfTrailingZeros(m) & k) != Integer.numberOfTrailingZeros(m)) {
        m &= m - 1;
      }
      if (m == 0) {
        search(counts, actions, family | (1 << k), k + 1);
      }
    }
  }

  /** Construct the sequence. */
  public A216193() {
    super(2, FINITE, new Z[0]);
    // Mincuts form an antichain of subsets of the five variables.
    final int[] counts = new int[11];
    final ArrayList<int[]> actions = new ArrayList<>();
    final Permutation perm = new Permutation(5);
    int[] p;
    while ((p = perm.next()) != null) {
      final int[] images = new int[32];
      for (int k = 1; k < images.length; ++k) {
        final int bit = Integer.numberOfTrailingZeros(k);
        images[k] = images[k & (k - 1)] | (1 << p[bit]);
      }
      actions.add(images);
    }
    search(counts, actions, 0, 1);
    for (int n = 2; n < counts.length; ++n) {
      add(Z.valueOf(counts[n]));
    }
  }
}
