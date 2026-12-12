package irvine.oeis.a151;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A151726 First differences of A151725.
 * @author Gregory Morse
 */
public class A151726 extends DifferenceSequence {

  /** Construct the sequence. */
  public A151726() {
    super(0, new PrependSequence(new A151725(), 0));
  }
}
