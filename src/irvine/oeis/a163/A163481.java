package irvine.oeis.a163;

import irvine.oeis.PrependSequence;
import irvine.oeis.a208.A208665;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163481 Row 0 of A163336 (column 0 of A163334).
 * @author Gregory Morse
 */
public class A163481 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163481() {
    super(0, new A163332(), new PrependSequence(new A208665(), 0));
  }
}
