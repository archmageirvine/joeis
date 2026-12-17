package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A071361 Largest n-digit prime with strictly decreasing digits.
 * @author Georg Fischer
 */
public class A071361 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A071361() {
    super(1, false, Z::isProbablePrime, Selection.GREATEST);
  }
}
