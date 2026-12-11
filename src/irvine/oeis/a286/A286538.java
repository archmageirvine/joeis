package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a267.A267111;
import irvine.oeis.a278.A278222;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286538 a(n) = A278222(A267111(n)).
 * @author Gregory Morse
 */
public class A286538 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286538() {
    super(1, DirectSequence.create(new A278222()), new A267111());
  }
}
