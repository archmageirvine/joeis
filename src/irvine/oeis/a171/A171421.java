package irvine.oeis.a171;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000010;
import irvine.oeis.a167.A167706;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A171421 Euler totient function of the n-th single or isolated number.
 * @author Gregory Morse
 */
public class A171421 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A171421() {
    super(1, DirectSequence.create(new A000010()), new A167706());
  }
}
