package irvine.oeis;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;

/**
 * Positions of successive values in a permutation, without a key or position size cutoff.
 * @author Gregory Morse
 */
public class PermutationInverseSequence extends AbstractSequence {

  private final Sequence mPermutation;
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mPosition;
  private Z mWanted;

  /**
   * Construct the inverse using the published number and position origins.
   * @param offset offset of the inverse
   * @param permutation underlying permutation
   * @param first smallest value to seek
   */
  public PermutationInverseSequence(final int offset, final Sequence permutation, final Z first) {
    super(offset);
    mPermutation = permutation;
    mPosition = Z.valueOf(permutation.getOffset() - 1L);
    mWanted = first;
  }

  @Override
  public Z next() {
    final Z wanted = mWanted;
    mWanted = wanted.add(1);
    final Z known = mPositions.remove(wanted);
    if (known != null) {
      return known;
    }
    while (true) {
      final Z value = mPermutation.next();
      if (value == null) {
        return null;
      }
      mPosition = mPosition.add(1);
      final int c = value.compareTo(wanted);
      if (c == 0) {
        return mPosition;
      }
      if (c > 0) {
        mPositions.putIfAbsent(value, mPosition);
      }
    }
  }
}
