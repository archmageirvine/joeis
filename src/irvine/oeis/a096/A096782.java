package irvine.oeis.a096;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A096782 A096780(A096780(n)).
 * @author Gregory Morse
 */
public class A096782 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A096782() {
    super(1, DirectSequence.create(new A096780()), new A096780());
  }
}
