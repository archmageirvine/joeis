package irvine.oeis.a071;

import irvine.math.z.Z;
import irvine.oeis.base.MonotoneDigitSequence;

/**
 * A071362 Smallest n-digit prime with strictly increasing digits.
 * @author Georg Fischer
 */
public class A071362 extends MonotoneDigitSequence {

  /** Construct the sequence. */
  public A071362() {
    super(1, true, Z::isProbablePrime, Selection.LEAST);
  }
}
