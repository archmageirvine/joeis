package irvine.oeis.a380;

import irvine.oeis.DirectSequence;
import irvine.oeis.a069.A069290;
import irvine.oeis.a268.A268335;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A380325 The sum of the square roots of the squares that divide the n-th exponentially odd number.
 * @author Gregory Morse
 */
public class A380325 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A380325() {
    super(1, DirectSequence.create(new A069290()), new A268335());
  }
}
