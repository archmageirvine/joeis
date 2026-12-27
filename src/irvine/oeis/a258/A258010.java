package irvine.oeis.a258;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a230.A230422;

/**
 * A258010 First differences of A230422.
 * @author Gregory Morse
 */
public class A258010 extends DifferenceSequence {

  /** Construct the sequence. */
  public A258010() {
    super(1, new A230422());
  }
}
