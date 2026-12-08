package irvine.oeis.a187;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A187217 Number of Q-toothpicks added at n-th stage to the structure of A187216.
 * @author Gregory Morse
 */
public class A187217 extends DifferenceSequence {

  /** Construct the sequence. */
  public A187217() {
    super(0, new PrependSequence(new A187216(), 0));
  }
}
