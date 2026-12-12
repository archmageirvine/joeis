package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;

/**
 * Standard composition ranks of the run lengths of binary indices.
 * @author Gregory Morse
 */
public class BinaryIndexRunRank extends RunsBaseSequence {

  /** Direction of runs or selection of anti-runs. */
  public enum Mode {
    /** Split the list of binary indices at consecutive pairs. */
    ANTIRUN,
    /** Read runs from the highest bit. */
    HIGH_TO_LOW,
    /** Read runs from the lowest bit. */
    LOW_TO_HIGH
  }

  private final Mode mMode;

  /**
   * Choose the grouping and order of binary indices.
   * @param mode run mode
   */
  protected BinaryIndexRunRank(final Mode mode) {
    super(0);
    mMode = mode;
  }

  private static int[] antiRuns(final Z n) {
    final int[] groups = new int[n.bitCount()];
    int count = 0;
    int length = 0;
    int previous = -2;
    for (int j = 0; j < n.bitLength(); ++j) {
      if (n.testBit(j)) {
        if (j == previous + 1) {
          groups[count++] = length;
          length = 0;
        }
        ++length;
        previous = j;
      }
    }
    groups[count++] = length;
    return Arrays.copyOf(groups, count);
  }

  @Override
  public Z next() {
    mK = mK.add(1);
    if (mK.isZero()) {
      return Z.ZERO;
    }
    if (mMode == Mode.ANTIRUN) {
      return CompositionParts.rank(antiRuns(mK));
    }
    final int[] runs = getRunLengths(mK, 2);
    final int[] ones = new int[(runs.length + 1) / 2];
    for (int j = 0; j < ones.length; ++j) {
      ones[j] = runs[2 * (mMode == Mode.HIGH_TO_LOW ? j : ones.length - 1 - j)];
    }
    return CompositionParts.rank(ones);
  }
}
