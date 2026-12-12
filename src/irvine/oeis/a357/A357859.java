package irvine.oeis.a357;

import irvine.oeis.a005.A005843;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A357859 Number of integer factorizations of 2n into distinct even factors.
 * @author Gregory Morse
 */
public class A357859 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A357859() {
    super(1, new A357860(), new A005843());
  }
}
