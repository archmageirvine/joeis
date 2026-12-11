package irvine.oeis.a168;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000720;
import irvine.oeis.a167.A167706;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A168543 pi(n-th single or isolated number).
 * @author Gregory Morse
 */
public class A168543 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A168543() {
    super(1, DirectSequence.create(new A000720()), new A167706());
  }
}
