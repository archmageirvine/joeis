package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Least integer whose final digit has already occurred as often as
 * indicated by the preceding digits.
 * @author Gregory Morse
 */
public class TrueAlreadySequence extends Sequence0 {

  private final int mBase;
  private final Z[] mCandidates;

  /**
   * Construct the sequence starting at zero.
   * @param base digit base
   */
  protected TrueAlreadySequence(final int base) {
    mBase = base;
    mCandidates = new Z[base];
    for (int k = 0; k < base; ++k) {
      mCandidates[k] = Z.valueOf(k);
    }
  }

  @Override
  public Z next() {
    // Candidate d is base times the occurrence count of d, plus d.
    final Z result = Arrays.stream(mCandidates).min(Z::compareTo).orElseThrow();
    for (final char c : result.toString(mBase).toCharArray()) {
      final int d = Character.digit(c, mBase);
      mCandidates[d] = mCandidates[d].add(mBase);
    }
    return result;
  }
}
