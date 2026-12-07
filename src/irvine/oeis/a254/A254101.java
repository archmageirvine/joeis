package irvine.oeis.a254;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000265;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A254101 Square array A(row,col) = A000265(A254051(row,col)).
 * @author Gregory Morse
 */
public class A254101 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A254101() {
    super(1, DirectSequence.create(new A000265()), new A254051());
  }
}
