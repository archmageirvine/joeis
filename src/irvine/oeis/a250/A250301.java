package irvine.oeis.a250;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A250301 First differences of A250300.
 * @author Gregory Morse
 */
public class A250301 extends DifferenceSequence {

  /** Construct the sequence. */
  public A250301() {
    super(0, new PrependSequence(new A250300(), 0));
  }
}
