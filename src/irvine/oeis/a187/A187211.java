package irvine.oeis.a187;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A187211 First differences of A187210.
 * @author Gregory Morse
 */
public class A187211 extends DifferenceSequence {

  /** Construct the sequence. */
  public A187211() {
    super(0, new PrependSequence(new A187210(), 0));
  }
}
