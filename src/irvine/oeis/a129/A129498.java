package irvine.oeis.a129;

import irvine.oeis.DirectSequence;
import irvine.oeis.a034.A034683;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A129498 Unitary abundancy of n-th unitary abundant number: usigma(k)-2k if this is &gt; 0.
 * @author Gregory Morse
 */
public class A129498 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A129498() {
    super(1, DirectSequence.create(new A129468()), new A034683());
  }
}
