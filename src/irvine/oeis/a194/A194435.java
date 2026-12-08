package irvine.oeis.a194;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A194435 Number of toothpicks or D-toothpicks added at n-th stage to the structure of A194434.
 * @author Gregory Morse
 */
public class A194435 extends DifferenceSequence {

  /** Construct the sequence. */
  public A194435() {
    super(0, new PrependSequence(new A194434(), 0));
  }
}
