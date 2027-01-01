package irvine.oeis.a137;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A137822 First differences of A137821.
 * @author Gregory Morse
 */
public class A137822 extends DifferenceSequence {

  /** Construct the sequence. */
  public A137822() {
    super(1, new PrependSequence(0, new A137821(), 0));
  }
}
