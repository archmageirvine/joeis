package irvine.oeis.a135;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A135088 Number of digits between successive occurrences of digit 1 in decimal representation of Pi.
 * @author Gregory Morse
 */
public class A135088 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A135088() {
    super(1, new DifferenceSequence(1, new FilterPositionSequence(1, new A000796(), 1)), k -> k.subtract(1));
  }
}
