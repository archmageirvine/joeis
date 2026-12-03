package irvine.oeis.a097;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a087.A087711;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A097523 a(n) = least k such that k - prime(n) and k + prime(n) are both prime.
 * @author Gregory Morse
 */
public class A097523 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A097523() {
    super(1, DirectSequence.create(new A087711()), new A000040());
  }
}
