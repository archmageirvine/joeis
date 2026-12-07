package irvine.oeis.a344;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000188;
import irvine.oeis.a057.A057567;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A344417 Number of palindromic factorizations of n.
 * @author Gregory Morse
 */
public class A344417 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A344417() {
    super(1, DirectSequence.create(new A057567()), new A000188());
  }
}
