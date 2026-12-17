package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A071360 Smallest n-digit prime with strictly decreasing digits.
 * @author Georg Fischer
 */
public class A071360 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A071360() {
    super(1, false, Z::isProbablePrime, Selection.LEAST);
  }
}
