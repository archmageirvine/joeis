package irvine.oeis.a242;

import irvine.oeis.DirectSequence;
import irvine.oeis.a225.A225891;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A242420 Self-inverse permutation of positive integers: a(n) = (A006530(n)^(A071178(n)-1)) * A243057(n).
 * @author Gregory Morse
 */
public class A242420 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A242420() {
    super(1, DirectSequence.create(new A225891()), new A242419());
  }
}
