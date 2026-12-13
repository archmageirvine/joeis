package irvine.oeis.a163;

import irvine.oeis.a037.A037314;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163480 Row 0 of A163334 (column 0 of A163336).
 * @author Gregory Morse
 */
public class A163480 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163480() {
    super(0, new A163332(), new A037314());
  }
}
