package irvine.oeis.a181;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000043;
import irvine.oeis.a147.A147538;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A181710 Near-perfect numbers (A181595) of the form m*2^p, where m = 2^(p-1)*(2^p-1) is a perfect number (A000396).
 * @author Gregory Morse
 */
public class A181710 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A181710() {
    super(1, DirectSequence.create(new A147538()), new A000043());
  }
}
