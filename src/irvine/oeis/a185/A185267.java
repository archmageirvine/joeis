package irvine.oeis.a185;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a082.A082216;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A185267 Smallest palindrome beginning with n-th prime.
 * @author Gregory Morse
 */
public class A185267 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A185267() {
    super(1, DirectSequence.create(new A082216()), new A000040());
  }
}
