package irvine.oeis.a357;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A357371 a(1) = 1, thereafter, first differences of A357370.
 * @author Gregory Morse
 */
public class A357371 extends PrependSequence {

  /** Construct the sequence. */
  public A357371() {
    super(1, new DifferenceSequence(2, new A357370()), 1);
  }
}
