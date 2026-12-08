package irvine.oeis.a194;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A194701 Number of toothpicks or D-toothpicks added at n-th stage to the structure of A194700.
 * @author Gregory Morse
 */
public class A194701 extends DifferenceSequence {

  /** Construct the sequence. */
  public A194701() {
    super(0, new PrependSequence(new A194700(), 0));
  }
}
