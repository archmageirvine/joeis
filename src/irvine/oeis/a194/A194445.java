package irvine.oeis.a194;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A194445 Number of toothpicks or D-toothpicks added at n-th stage to the structure of A194444.
 * @author Gregory Morse
 */
public class A194445 extends DifferenceSequence {

  /** Construct the sequence. */
  public A194445() {
    super(0, new PrependSequence(new A194444(), 0));
  }
}
