package irvine.oeis.a139;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A139726 Number of digits between successive occurrences of digit 8 in decimal representation of Pi.
 * @author Gregory Morse
 */
public class A139726 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A139726() {
    super(1, new DifferenceSequence(1, new FilterPositionSequence(1, new A000796(), 8)), k -> k.subtract(1));
  }
}
