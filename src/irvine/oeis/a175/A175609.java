package irvine.oeis.a175;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A175609 The difference between maximal run length and minimal run length in binary representation of n-th prime.
 * @author Gregory Morse
 */
public class A175609 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A175609() {
    super(1, DirectSequence.create(new A175599()), new A000040());
  }
}
