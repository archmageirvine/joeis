package irvine.oeis.a088;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A088214 Numbers less than the maximum possible determinant A085000(3)=412 not occurring as determinant of a 3 X 3 matrix with elements 1..9.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A088214 extends FiniteSequence {

  /** Construct the sequence. */
  public A088214() {
    super(1, FINITE, new Z[0]);
    final BitSet found = new BitSet();
    final Permutation perm = new Permutation(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9});
    int[] a;
    while ((a = perm.next()) != null) {
      // Interchanging two rows negates the determinant.
      found.set(Math.abs(a[0] * (a[4] * a[8] - a[5] * a[7]) - a[1] * (a[3] * a[8] - a[5] * a[6]) + a[2] * (a[3] * a[7] - a[4] * a[6])));
    }
    for (int k = found.nextClearBit(1); k < found.length(); k = found.nextClearBit(k + 1)) {
      add(Z.valueOf(k));
    }
  }
}
