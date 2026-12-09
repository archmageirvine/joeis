package irvine.oeis.a269;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003188;
import irvine.oeis.a252.A252756;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A269856 Permutation of natural numbers: a(1) = 0, a(2) = 1, a(2n) = A001969(1+a(n)), a(2n+1) = A000069(1+a(A268674(2n+1))).
 * @author Gregory Morse
 */
public class A269856 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A269856() {
    super(1, DirectSequence.create(new A003188()), new A252756());
  }
}
