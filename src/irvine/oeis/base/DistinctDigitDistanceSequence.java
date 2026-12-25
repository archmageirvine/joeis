package irvine.oeis.base;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Greedy concatenation in which all distances between occurrences of a digit differ.
 * @author Gregory Morse
 */
public class DistinctDigitDistanceSequence extends Sequence1 {
  private final char mDigit;
  private final List<Z> mPositions = new ArrayList<>();
  private final Set<Z> mDistances = new HashSet<>();
  private final Set<Z> mUsed = new HashSet<>();
  private Z mLength = Z.ZERO;
  private Z mFirstUnused = Z.ZERO;

  /**
   * Choose the distinguished digit.
   * @param digit decimal digit
   */
  protected DistinctDigitDistanceSequence(final int digit) {
    mDigit = (char) ('0' + digit);
  }

  private boolean addDistances(final Z position, final List<Z> earlier, final Set<Z> additions) {
    for (final Z previous : earlier) {
      final Z difference = position.subtract(previous);
      if (mDistances.contains(difference) || !additions.add(difference)) {
        return false;
      }
    }
    return true;
  }

  private boolean append(final String word) {
    final List<Z> positions = new ArrayList<>();
    final Set<Z> additions = new HashSet<>();
    for (int j = 0; j < word.length(); ++j) {
      if (word.charAt(j) == mDigit) {
        final Z position = mLength.add(j);
        if (!addDistances(position, mPositions, additions) || !addDistances(position, positions, additions)) {
          return false;
        }
        positions.add(position);
      }
    }
    mPositions.addAll(positions);
    mDistances.addAll(additions);
    mLength = mLength.add(word.length());
    return true;
  }

  @Override
  public Z next() {
    Z candidate = mFirstUnused;
    while (mUsed.contains(candidate) || !append(candidate.toString())) {
      candidate = candidate.add(1);
    }
    mUsed.add(candidate);
    while (mUsed.contains(mFirstUnused)) {
      mFirstUnused = mFirstUnused.add(1);
    }
    return candidate;
  }
}
