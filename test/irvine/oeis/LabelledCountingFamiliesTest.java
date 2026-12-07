package irvine.oeis;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.a102.A102287;
import irvine.oeis.a281.A281097;
import irvine.oeis.a362.A362495;
import irvine.oeis.a363.A363452;
import irvine.oeis.a363.A363453;
import irvine.oeis.a378.A378279;
import irvine.util.Permutation;
import junit.framework.TestCase;

/**
 * Independent enumeration for labelled counting families.
 * @author Gregory Morse
 */
public class LabelledCountingFamiliesTest extends TestCase {

  public void testPermutationPowers() {
    for (int power = 2; power <= 10; ++power) {
      final Sequence seq = new PermutationPowerSequence(power);
      for (int n = 0; n <= 7; ++n) {
        final Set<Long> powers = new HashSet<>();
        final Permutation perm = new Permutation(n);
        int[] p;
        while ((p = perm.next()) != null) {
          long code = 0;
          for (int i = 0; i < n; ++i) {
            int j = i;
            for (int k = 0; k < power; ++k) {
              j = p[j];
            }
            code = n * code + j;
          }
          powers.add(code);
        }
        assertEquals(Z.valueOf(powers.size()), seq.next());
      }
    }
  }

  private static void blockCounts(final int[] blocks, final int n, final int pos, final int used, final long[] counts) {
    if (pos == n) {
      for (int j = 0; j < used; ++j) {
        final int b = blocks[j];
        if ((Integer.bitCount(b) & 1) == 0) {
          ++counts[0];
        }
        final boolean even = (b & 0xAA) != 0;
        final boolean odd = (b & 0x55) != 0;
        ++counts[even ? odd ? 1 : 3 : 2];
      }
      return;
    }
    final int bit = 1 << pos;
    for (int j = 0; j <= used; ++j) {
      blocks[j] |= bit;
      blockCounts(blocks, n, pos + 1, Math.max(used, j + 1), counts);
      blocks[j] ^= bit;
    }
  }

  public void testMarkedBlocks() {
    final Sequence evenSize = new A102287();
    final Sequence mixed = new A362495();
    final Sequence oddOnly = new A363452();
    final Sequence evenOnly = new A363453();
    for (int n = 0; n <= 8; ++n) {
      final long[] counts = new long[4];
      blockCounts(new int[n], n, 0, 0, counts);
      if (n > 0) {
        assertEquals(Z.valueOf(counts[0]), evenSize.next());
      }
      assertEquals(Z.valueOf(counts[1]), mixed.next());
      assertEquals(Z.valueOf(counts[2]), oddOnly.next());
      assertEquals(Z.valueOf(counts[3]), evenOnly.next());
    }
  }

  public void testS3Actions() {
    final Sequence seq = new A281097();
    final Sequence images = new A378279();
    for (int n = 0; n <= 5; ++n) {
      final List<int[]> perms = new ArrayList<>();
      final Permutation perm = new Permutation(n);
      int[] p;
      while ((p = perm.next()) != null) {
        perms.add(p.clone());
      }
      long total = 0;
      long injective = 0;
      for (final int[] s : perms) {
        for (final int[] t : perms) {
          boolean valid = true;
          boolean trivialT = true;
          for (int i = 0; i < n && valid; ++i) {
            valid = s[s[i]] == i && t[t[t[i]]] == i && s[t[s[i]]] == t[t[i]];
            trivialT &= t[i] == i;
          }
          if (valid) {
            ++total;
            if (!trivialT) {
              ++injective;
            }
          }
        }
      }
      assertEquals(Z.valueOf(total), seq.next());
      assertEquals(Z.valueOf(injective / 6), images.next());
    }
  }
}
