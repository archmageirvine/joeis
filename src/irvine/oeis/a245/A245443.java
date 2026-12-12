package irvine.oeis.a245;

import irvine.oeis.a165.A165199;
import irvine.oeis.a193.A193231;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245443 Permutation of nonnegative integers: a(n) = A165199(A193231(n)).
 * @author Gregory Morse
 */
public class A245443 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245443() {
    super(0, new A165199(), new A193231());
  }
}
