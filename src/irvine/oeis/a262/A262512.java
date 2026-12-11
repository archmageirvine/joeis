package irvine.oeis.a262;

import irvine.oeis.DirectSequence;
import irvine.oeis.a082.A082284;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A262512 Sequence gives the unique x for each term of A262511 which contains those numbers n that have exactly one solution to x - d(x) = n, where d(n) is the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A262512 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A262512() {
    super(1, DirectSequence.create(new A082284()), new A262511());
  }
}
