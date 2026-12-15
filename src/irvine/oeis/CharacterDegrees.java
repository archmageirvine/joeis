package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;

/**
 * Irreducible character degrees of symmetric and alternating groups.
 * @author Gregory Morse
 */
public class CharacterDegrees extends FiniteSequence {

  /**
   * Return the degrees in increasing order with multiplicities.
   * @param n number of letters
   * @param alternating true for the alternating group
   * @return the character degrees
   */
  public static List<Z> degrees(final int n, final boolean alternating) {
    final List<Z> degrees = new ArrayList<>();
    final IntegerPartition partitions = new IntegerPartition(n);
    int[] p;
    while ((p = partitions.next()) != null) {
      // Conjugate partitions restrict to the same character on A_n.
      final int cmp = alternating && n >= 2 ? Arrays.compare(p, IntegerPartition.dual(p)) : 1;
      if (cmp >= 0) {
        final Z d = IntegerPartition.numStandardYoungTableaux(p);
        if (cmp == 0) {
          // A self-conjugate partition splits into two equal degrees.
          degrees.add(d.divide2());
          degrees.add(d.divide2());
        } else {
          degrees.add(d);
        }
      }
    }
    Collections.sort(degrees);
    return degrees;
  }

  /**
   * Construct the sequence.
   * @param n number of letters
   * @param alternating true for the alternating group
   */
  public CharacterDegrees(final int n, final boolean alternating) {
    super(1, FINITE, degrees(n, alternating));
  }
}
