package irvine.oeis.a220;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A220525 Number of toothpicks or D-toothpicks added at n-th stage to the structure of A220524.
 * @author Gregory Morse
 */
public class A220525 extends DifferenceSequence {

  /** Construct the sequence. */
  public A220525() {
    super(0, new PrependSequence(new A220524(), 0));
  }
}
