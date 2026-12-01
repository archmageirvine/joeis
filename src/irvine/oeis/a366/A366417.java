package irvine.oeis.a366;

import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.a006.A006571;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A366417 a(n) = A006571(A005117(n)).
 * @author Gregory Morse
 */
public class A366417 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A366417() {
    super(1, DirectSequence.create(new A006571()), new A005117());
  }
}
