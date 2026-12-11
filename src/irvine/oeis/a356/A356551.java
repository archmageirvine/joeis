package irvine.oeis.a356;

import irvine.oeis.a005.A005132;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A356551 a(n) = A005132(n+2) - A005132(n).
 * @author Gregory Morse
 */
public class A356551 extends PairTransformSequence {

  /** Construct the sequence. */
  public A356551() {
    super(0, new A005132(), new A005132().skip(2), (n, u, v) -> v.subtract(u));
  }
}
