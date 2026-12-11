package irvine.oeis.a096;

import irvine.oeis.a002.A002264;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A096606 a(n) = A002264(n-1) - A096605(n).
 * @author Gregory Morse
 */
public class A096606 extends PairTransformSequence {

  /** Construct the sequence. */
  public A096606() {
    super(1, new A002264(), new A096605(), (n, u, v) -> u.subtract(v));
  }
}
