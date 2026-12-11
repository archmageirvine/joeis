package irvine.oeis.a245;

import irvine.oeis.DirectSequence;
import irvine.oeis.a165.A165199;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245444 Permutation of nonnegative integers: a(n) = A193231(A165199(n)).
 * @author Gregory Morse
 */
public class A245444 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245444() {
    super(0, DirectSequence.create(new A193231()), new A165199());
  }
}
