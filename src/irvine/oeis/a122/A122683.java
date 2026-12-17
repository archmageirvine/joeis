package irvine.oeis.a122;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A122683 Squares with strictly increasing digits.
 * @author Georg Fischer
 */
public class A122683 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A122683() {
    super(1, true, Z::isSquare, Selection.ALL);
  }
}
