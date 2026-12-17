package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A071363 Largest n-digit prime with strictly increasing digits.
 * @author Georg Fischer
 */
public class A071363 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A071363() {
    super(1, true, Z::isProbablePrime, Selection.GREATEST);
  }
}
