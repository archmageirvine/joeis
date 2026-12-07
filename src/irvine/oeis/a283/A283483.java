package irvine.oeis.a283;

import irvine.oeis.DirectSequence;
import irvine.oeis.a090.A090880;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A283483 Sums of distinct nonzero terms of A003462: a(n) = Sum_{k&gt;=0} A030308(n,k)*A003462(1+k).
 * @author Gregory Morse
 */
public class A283483 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A283483() {
    super(0, DirectSequence.create(new A090880()), new A283477());
  }
}
