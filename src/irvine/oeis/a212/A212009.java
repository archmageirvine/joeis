package irvine.oeis.a212;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A212009 Number of toothpicks or D-toothpicks added at n-th stage in the toothpick structure of A212008.
 * @author Gregory Morse
 */
public class A212009 extends DifferenceSequence {

  /** Construct the sequence. */
  public A212009() {
    super(0, new PrependSequence(new A212008(), 0));
  }
}
