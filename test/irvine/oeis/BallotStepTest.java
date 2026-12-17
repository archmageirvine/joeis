package irvine.oeis;

import junit.framework.TestCase;

/**
 * Tests ballot step statistics.
 * @author Gregory Morse
 */
public class BallotStepTest extends TestCase {

  public void testRows() {
    // At length three the words are 111, 112, 121 and 123.
    for (final BallotExtrema.Statistic stat : BallotExtrema.Statistic.values()) {
      final BallotExtrema seq = new BallotExtrema(0, stat, -1);
      for (int k = 0; k < 6; ++k) {
        seq.next();
      }
      final int[] row = stat == BallotExtrema.Statistic.FLATS ? new int[] {2, 1, 1, 0} : stat == BallotExtrema.Statistic.ASCENT ? new int[] {1, 3, 0, 0} : new int[] {3, 1, 0, 0};
      for (final int count : row) {
        assertEquals(count, seq.next().intValueExact());
      }
    }
  }
}
