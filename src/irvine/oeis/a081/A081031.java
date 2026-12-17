package irvine.oeis.a081;

import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A081031 Positions of white keys on piano keyboard, starting with A0 = the 1st key.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A081031 extends FiniteSequence {

  // The seven naturals are successive fifths starting at F (key 9).
  private static boolean isWhite(final int key) {
    return Math.floorMod(7 * (key - 9), 12) < 7;
  }

  // Within a group, successive black keys are a whole tone apart.
  private static int blackRun(final int key) {
    int end = key;
    while (end <= 88 && !isWhite(end)) {
      end += 2;
    }
    return (end - key) / 2;
  }

  protected A081031(final boolean groups) {
    super(1, FINITE, groups
      ? IntStream.rangeClosed(2, 88).filter(k -> !isWhite(k) && (k == 2 || isWhite(k - 2))).map(A081031::blackRun).toArray()
      : IntStream.rangeClosed(1, 88).filter(A081031::isWhite).toArray());
  }

  /** Construct the sequence. */
  public A081031() {
    this(false);
  }
}
