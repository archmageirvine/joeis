package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a139.A139391;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286370 a(n) = A286369(A139391(n)).
 * @author Gregory Morse
 */
public class A286370 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286370() {
    super(1, DirectSequence.create(new A286369()), new A139391());
  }
}
