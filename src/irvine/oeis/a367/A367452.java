package irvine.oeis.a367;

import irvine.oeis.DirectSequence;
import irvine.oeis.a005.A005117;
import irvine.oeis.a086.A086971;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A367452 Number of semiprime divisors of the n-th squarefree number (A005117).
 * @author Gregory Morse
 */
public class A367452 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A367452() {
    super(1, DirectSequence.create(new A086971()), new A005117());
  }
}
