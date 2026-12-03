package irvine.oeis.a331;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a065.A065363;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A331112 Sum of the digits of the n-th prime number in balanced ternary.
 * @author Gregory Morse
 */
public class A331112 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A331112() {
    super(1, DirectSequence.create(new A065363()), new A000040());
  }
}
