package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048673;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286373 a(n) = A286366(A048673(n)).
 * @author Gregory Morse
 */
public class A286373 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286373() {
    super(1, DirectSequence.create(new A286366()), new A048673());
  }
}
