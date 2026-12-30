package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a226.A226062;

/**
 * A227753 Numbers which do not occur in A226062; numbers which encode Garden of Eden partitions in Bulgarian Solitaire in runlengths of their binary representation.
 * @author Gregory Morse
 */
public class A227753 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    while (true) {
      final int[] parts = A226062.partition(Z.valueOf(++mN));
      // Undoing a move requires a pile with at least one card per other pile.
      if (parts[parts.length - 1] < parts.length - 1) {
        return Z.valueOf(mN);
      }
    }
  }
}
