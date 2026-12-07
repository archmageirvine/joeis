package irvine.oeis.a390;

import irvine.oeis.DirectSequence;
import irvine.oeis.a162.A162643;
import irvine.oeis.a348.A348271;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A390961 The sum of the noninfinitary divisors of the numbers whose number of divisors is not a power of 2 (A162643).
 * @author Gregory Morse
 */
public class A390961 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A390961() {
    super(1, DirectSequence.create(new A348271()), new A162643());
  }
}
