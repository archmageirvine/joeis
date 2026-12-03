package irvine.oeis.a245;

import irvine.oeis.a091.A091204;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245822 Permutation of natural numbers: a(n) = A245704(A091204(n)).
 * @author Gregory Morse
 */
public class A245822 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245822() {
    super(1, new A245704(), new A091204());
  }
}
