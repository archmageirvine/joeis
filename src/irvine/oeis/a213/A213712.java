package irvine.oeis.a213;

import irvine.oeis.a000.A000120;
import irvine.oeis.a179.A179016;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A213712 a(n) = A000120(A179016(n)).
 * @author Gregory Morse
 */
public class A213712 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A213712() {
    super(0, new A000120(), new A179016());
  }
}
