package irvine.oeis.a219;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002322;
import irvine.oeis.a049.A049283;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A219792 Least k such that phi(k) = lambda(n), or 0 if there is no such k.
 * @author Gregory Morse
 */
public class A219792 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A219792() {
    super(1, DirectSequence.create(new A049283()), new A002322());
  }
}
