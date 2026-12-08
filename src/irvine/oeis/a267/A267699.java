package irvine.oeis.a267;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A267699 First differences of A267698.
 * @author Gregory Morse
 */
public class A267699 extends DifferenceSequence {

  /** Construct the sequence. */
  public A267699() {
    super(0, new PrependSequence(new A267698(), 0));
  }
}
