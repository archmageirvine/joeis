package irvine.oeis.base;

import java.util.function.IntPredicate;
import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * Filter the displays of a 24-hour digital clock.
 * @author Gregory Morse
 */
public class DigitalClockSequence extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param seconds include seconds in the display
   * @param elapsed return elapsed time since midnight instead of the display
   * @param accept test on the displayed number
   */
  protected DigitalClockSequence(final boolean seconds, final boolean elapsed, final IntPredicate accept) {
    super(1, FINITE, IntStream.range(0, seconds ? 86400 : 1440)
      .filter(k -> accept.test(display(k, seconds)))
      .map(k -> elapsed ? k : display(k, seconds)).toArray());
  }

  private static int display(final int k, final boolean seconds) {
    final int minutes = seconds ? k / 60 : k;
    final int hhmm = 100 * (minutes / 60) + minutes % 60;
    return seconds ? 100 * hhmm + k % 60 : hhmm;
  }
}
