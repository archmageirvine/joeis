package irvine.oeis.a269;

import irvine.oeis.a252.A252756;
import irvine.oeis.a267.A267112;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269852 Permutation of natural numbers: a(1) = 0, after which, a(2n) = A087686(1+a(n)), a(2n+1) = A088359(a(A268674(2n+1))).
 * @author Gregory Morse
 */
public class A269852 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269852() {
    super(1, new A267112(), new A252756().skip(), null, 0);
  }
}
