package irvine.oeis.a172;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A172305 Number of L-toothpicks added to the L-toothpick structure of A172304 at the n-th stage.
 * @author Gregory Morse
 */
public class A172305 extends DifferenceSequence {

  /** Construct the sequence. */
  public A172305() {
    super(0, new PrependSequence(new A172304(), 0));
  }
}
