package irvine.oeis.a115;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a055.A055017;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A115259 Difference between the sum of digits in odd positions and the sum of digits in even positions of prime numbers.
 * @author Gregory Morse
 */
public class A115259 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A115259() {
    super(1, DirectSequence.create(new A055017()), new A000040());
  }
}
