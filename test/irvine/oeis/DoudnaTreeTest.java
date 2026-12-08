package irvine.oeis;

import java.util.Random;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a005.A005940;
import irvine.oeis.a005.DoudnaTree;
import irvine.oeis.a163.A163511;
import irvine.oeis.a252.A252463;
import irvine.oeis.a365.A365802;
import irvine.oeis.a366.A366287;
import irvine.oeis.a366.A366391;
import junit.framework.TestCase;

/**
 * Tests for Doudna-tree label operations and power positions.
 * @author Gregory Morse
 */
public class DoudnaTreeTest extends TestCase {

  public void testLabelOperations() {
    final A005940 codes = new A005940();
    final A252463 parent = new A252463();
    final A163511 mirrored = new A163511();
    final Z[] labels = new Z[1024];
    for (int k = 0; k < labels.length; ++k) {
      final Z rank = Z.valueOf(k);
      labels[k] = codes.next();
      assertEquals(rank, DoudnaTree.rank(labels[k]));
      assertEquals(rank.bitLength(), DoudnaTree.depth(labels[k]));
      assertEquals(labels[k / 2], parent.a(labels[k]));
      assertEquals(codes.a(DoudnaTree.mirror(rank).add(1)), mirrored.next());
    }
    final Random rng = new Random(348041L);
    for (int trial = 0; trial < 1024; ++trial) {
      final int i = rng.nextInt(labels.length);
      final int j = rng.nextInt(labels.length);
      int left = i;
      int right = j;
      while (left != right) {
        if (left > right) {
          left >>>= 1;
        } else {
          right >>>= 1;
        }
      }
      final int width = Integer.SIZE - Integer.numberOfLeadingZeros(left);
      assertEquals(labels[left], DoudnaTree.ancestor(labels[i], labels[j]));
      assertEquals(width, DoudnaTree.commonLength(labels[i], labels[j]));
      assertEquals(width, DoudnaTree.prefixLength(Z.valueOf(i), labels[j]));
      assertEquals(DoudnaTree.depth(labels[i]) - width, DoudnaTree.distance(labels[i], labels[j]));
    }
    for (long n = 4; n < 512; n += 2) {
      final Z label = Z.valueOf(n);
      assertTrue(DoudnaTree.depth(label) <= DoudnaTree.compositeDepthBound(n));
      assertEquals(DoudnaTree.distance(label, Functions.SIGMA1.z(label)), DoudnaTree.divisorSumDistance(label));
    }
  }

  public void testPowerPositions() {
    final Sequence[] seq = {new A365802(), new A366287(), new A366391()};
    final int[] exponent = {5, 7, 11};
    final Z[] next = {seq[0].next(), seq[1].next(), seq[2].next()};
    final A163511 mirrored = new A163511();
    for (int k = 0; k <= 1200; ++k) {
      final Z label = mirrored.next();
      final int power = label.isOne() ? 0 : label.isPower() == null ? 1 : (int) label.auxiliary();
      for (int i = 0; i < seq.length; ++i) {
        if (power % exponent[i] == 0) {
          assertEquals(Z.valueOf(k), next[i]);
          next[i] = seq[i].next();
        } else {
          assertTrue(next[i].compareTo(k) > 0);
        }
      }
    }
  }
}
