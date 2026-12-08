package irvine.oeis.a194;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A194433 Number of toothpicks and D-toothpicks added at n-th stage to the structure of A194432.
 * @author Gregory Morse
 */
public class A194433 extends DifferenceSequence {

  /** Construct the sequence. */
  public A194433() {
    super(0, new PrependSequence(new A194432(), 0));
  }
}
