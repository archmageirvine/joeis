package irvine.oeis.a139;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A139724 Number of digits between successive occurrences of digit 6 in decimal representation of Pi.
 * @author Gregory Morse
 */
public class A139724 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A139724() {
    super(1, new DifferenceSequence(1, new FilterPositionSequence(1, new A000796(), 6)), k -> k.subtract(1));
  }
}
