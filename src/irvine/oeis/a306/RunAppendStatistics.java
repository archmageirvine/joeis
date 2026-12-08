package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Generation statistics of the iterated run-length appending word.
 * @author Gregory Morse
 */
public class RunAppendStatistics extends AbstractSequence {

  /** Statistic of the current generation. */
  protected enum Mode {
    LENGTH, APPENDED, LAST, ONES, SYMBOLS, RUNS
  }

  private final RunAppendWord mWord = new RunAppendWord();
  private final Mode mMode;
  private Z mK = Z.ONE;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param mode reported statistic
   */
  protected RunAppendStatistics(final int offset, final Mode mode) {
    super(offset);
    mMode = mode;
  }

  @Override
  public Z next() {
    final Z result;
    switch (mMode) {
      case SYMBOLS:
      case RUNS:
        final boolean runs = mMode == Mode.RUNS;
        result = mWord.occurrences(mK, runs);
        if (mK.compareTo(mWord.maximum(runs)) < 0) {
          mK = mK.add(1);
          return result;
        }
        mK = Z.ONE;
        break;
      case LAST:
        result = mWord.last();
        break;
      case ONES:
        result = mWord.occurrences(Z.ONE, false);
        break;
      default:
        result = mWord.length(mMode == Mode.APPENDED);
        break;
    }
    mWord.advance();
    return result;
  }
}
