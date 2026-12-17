package irvine.oeis.a124;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A124683 Squares with strictly decreasing digits.
 * @author Georg Fischer
 */
public class A124683 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A124683() {
    super(1, false, Z::isSquare, Selection.ALL);
  }
}
