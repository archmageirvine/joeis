package irvine.oeis.a390;

import irvine.oeis.DirectSequence;
import irvine.oeis.a162.A162643;
import irvine.oeis.a348.A348341;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A390960 The number of noninfinitary divisors of the numbers whose number of divisors is not a power of 2 (A162643).
 * @author Gregory Morse
 */
public class A390960 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A390960() {
    super(1, DirectSequence.create(new A348341()), new A162643());
  }
}
