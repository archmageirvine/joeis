package irvine.oeis.a273;

import irvine.oeis.DirectSequence;
import irvine.oeis.a010.A010057;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A273592 a(n) = A010057(A273555(n)).
 * @author Gregory Morse
 */
public class A273592 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A273592() {
    super(1, DirectSequence.create(new A010057()), new A273555());
  }
}
