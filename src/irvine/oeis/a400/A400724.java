package irvine.oeis.a400;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a005.A005061;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A400724 Number of divisors of 4^n - 3^n.
 * @author Gregory Morse
 */
public class A400724 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A400724() {
    super(1, DirectSequence.create(new A000005()), new A005061());
  }
}
