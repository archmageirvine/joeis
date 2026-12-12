package irvine.oeis.a233;

import irvine.oeis.a054.A054429;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A233277 Permutation of nonnegative integers obtained by entangling complementary pair A005187 &amp; A055938 with odd and even numbers.
 * @author Gregory Morse
 */
public class A233277 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A233277() {
    super(0, new A054429(), new A233275().skip(), null, 0);
  }
}
