package irvine.oeis.a275;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048675;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275729 A275735-polynomials evaluated at x=2: a(n) = A048675(A275735(n)).
 * @author Gregory Morse
 */
public class A275729 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275729() {
    super(0, DirectSequence.create(new A048675()), new A275735());
  }
}
