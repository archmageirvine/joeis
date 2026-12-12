package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a233.A233275;
import irvine.oeis.a278.A278222;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286580 a(n) = A278222(A233275(n)).
 * @author Gregory Morse
 */
public class A286580 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286580() {
    super(0, DirectSequence.create(new A278222()), new A233275());
  }
}
