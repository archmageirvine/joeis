package irvine.oeis.a345;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000015;
import irvine.oeis.a008.A008864;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A345531 Smallest prime power greater than the n-th prime.
 * @author Gregory Morse
 */
public class A345531 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A345531() {
    super(1, DirectSequence.create(new A000015()), new A008864());
  }
}
