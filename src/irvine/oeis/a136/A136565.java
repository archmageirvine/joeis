package irvine.oeis.a136;

import irvine.oeis.DirectSequence;
import irvine.oeis.a066.A066328;
import irvine.oeis.a181.A181819;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A136565 a(n) = sum of the distinct values making up the exponents in the prime-factorization of n.
 * @author Gregory Morse
 */
public class A136565 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A136565() {
    super(1, DirectSequence.create(new A066328()), new A181819());
  }
}
