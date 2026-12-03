package irvine.oeis.a370;

import irvine.oeis.DirectSequence;
import irvine.oeis.a057.A057521;
import irvine.oeis.a332.A332881;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A370784 a(n) is the denominator of the sum of the reciprocals of the squarefree divisors of the powerful part of n.
 * @author Gregory Morse
 */
public class A370784 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A370784() {
    super(1, DirectSequence.create(new A332881()), new A057521());
  }
}
