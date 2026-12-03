package irvine.oeis.a390;

import irvine.oeis.DirectSequence;
import irvine.oeis.a072.A072587;
import irvine.oeis.a319.A319072;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A390959 The sum of the non-bi-unitary divisors of the numbers that are not exponentially odd.
 * @author Gregory Morse
 */
public class A390959 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A390959() {
    super(1, DirectSequence.create(new A319072()), new A072587());
  }
}
