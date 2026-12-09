package irvine.oeis.a130;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.a031.A031286;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A130633 Additive persistence of Fibonacci numbers.
 * @author Gregory Morse
 */
public class A130633 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A130633() {
    super(0, DirectSequence.create(new A031286()), new A000045());
  }
}
