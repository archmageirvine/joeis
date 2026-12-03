package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046099;
import irvine.oeis.a046.A046660;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382969 The excess of the n-th noncubefree number.
 * @author Gregory Morse
 */
public class A382969 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382969() {
    super(1, DirectSequence.create(new A046660()), new A046099());
  }
}
