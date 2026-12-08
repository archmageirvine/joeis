package irvine.oeis.a267;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A267695 First differences of A267694.
 * @author Gregory Morse
 */
public class A267695 extends DifferenceSequence {

  /** Construct the sequence. */
  public A267695() {
    super(0, new PrependSequence(new A267694(), 0));
  }
}
