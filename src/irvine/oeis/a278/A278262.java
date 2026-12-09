package irvine.oeis.a278;

import irvine.oeis.a179.A179016;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278262 a(n) = A278222(A179016(n)).
 * @author Gregory Morse
 */
public class A278262 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278262() {
    super(1, new A278222(), new A179016());
  }
}
