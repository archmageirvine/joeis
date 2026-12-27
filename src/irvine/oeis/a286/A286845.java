package irvine.oeis.a286;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A286845 Every 3-digit number 'a' such that there exist two other 3-digit numbers, 'b' and 'c', such that a - b = c, and a,b,c collectively use every digit 1-9 exactly once.
 * @author Georg Fischer, Gregory Morse
 */
public class A286845 extends FiniteSequence {

  /** Construct the sequence. */
  public A286845() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Integer> values = new TreeSet<>();
    final Permutation perm = Permutation.permuter(123456789);
    int[] d;
    while ((d = perm.next()) != null) {
      final int x = 100 * d[0] + 10 * d[1] + d[2];
      if (x == 100 * (d[3] + d[6]) + 10 * (d[4] + d[7]) + d[5] + d[8]) {
        values.add(x);
      }
    }
    for (final int n : values) {
      add(Z.valueOf(n));
    }
  }
}
