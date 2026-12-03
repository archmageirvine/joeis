package irvine.oeis.a402;

import irvine.oeis.DirectSequence;
import irvine.oeis.a051.A051903;
import irvine.oeis.a375.A375934;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A402246 Maximum exponent in the prime factorization of the numbers whose prime factorization has a second-largest exponent that equals 1.
 * @author Gregory Morse
 */
public class A402246 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A402246() {
    super(1, DirectSequence.create(new A051903()), new A375934());
  }
}
