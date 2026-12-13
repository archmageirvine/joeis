package irvine.oeis.a139;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A139725 Number of digits between successive occurrences of digit 7 in decimal representation of Pi.
 * @author Gregory Morse
 */
public class A139725 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A139725() {
    super(1, new DifferenceSequence(1, new FilterPositionSequence(1, new A000796(), 7)), k -> k.subtract(1));
  }
}
