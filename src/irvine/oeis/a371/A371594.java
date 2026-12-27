package irvine.oeis.a371;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a014.A014707;

/**
 * A371594 Starting positions of runs in the paperfolding sequence A014707.
 * @author Gregory Morse
 */
public class A371594 extends PrependSequence {

  /** Construct the sequence. */
  public A371594() {
    super(1, new FilterPositionSequence(1, 2, new DifferenceSequence(1, new A014707()), k -> !k.isZero()), 1L);
  }
}
