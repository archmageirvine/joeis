package irvine.oeis.a172;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A172309 Number of L-toothpicks added to the L-toothpick structure of A172308 (First quadrant) at the n-th stage.
 * @author Gregory Morse
 */
public class A172309 extends DifferenceSequence {

  /** Construct the sequence. */
  public A172309() {
    super(0, new PrependSequence(new A172308(), 0));
  }
}
