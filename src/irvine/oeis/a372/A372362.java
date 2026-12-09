package irvine.oeis.a372;

import irvine.oeis.DirectSequence;
import irvine.oeis.a371.A371093;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A372362 a(n) is the 2-adic valuation of 1 + 3*{the n-th iterate of 27 with Reduced Collatz-function R}.
 * @author Gregory Morse
 */
public class A372362 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A372362() {
    super(0, DirectSequence.create(new A371093()), new A372443());
  }
}
