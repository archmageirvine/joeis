package irvine.oeis.a163;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A163530 a(n) = A163528(n)+A163529(n).
 * @author Gregory Morse
 */
public class A163530 extends PairTransformSequence {

  /** Construct the sequence. */
  public A163530() {
    super(0, new A163528(), new A163529(), (n, u, v) -> u.add(v));
  }
}
