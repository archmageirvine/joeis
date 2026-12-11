package irvine.oeis.a278;

import irvine.oeis.DirectSequence;
import irvine.oeis.a046.A046523;
import irvine.oeis.a227.A227413;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278526 a(n) = A046523(A227413(n)).
 * @author Gregory Morse
 */
public class A278526 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278526() {
    super(1, DirectSequence.create(new A046523()), new A227413());
  }
}
