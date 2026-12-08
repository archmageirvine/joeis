package irvine.oeis.a187;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A187213 Number of Q-toothpicks added at n-th stage to the structure of A187212.
 * @author Gregory Morse
 */
public class A187213 extends DifferenceSequence {

  /** Construct the sequence. */
  public A187213() {
    super(0, new PrependSequence(new A187212(), 0));
  }
}
