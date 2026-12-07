package irvine.oeis.a281;

import irvine.oeis.DirectSequence;
import irvine.oeis.a067.A067742;
import irvine.oeis.a071.A071562;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A281007 Number of middle divisors of the n-th number that has middle divisors.
 * @author Gregory Morse
 */
public class A281007 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A281007() {
    super(1, DirectSequence.create(new A067742()), new A071562());
  }
}
