package irvine.oeis.a372;

import irvine.oeis.a280.A280864;
import irvine.oeis.a280.A280866;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A372063 a(n) = A280864(n) - A280866(n).
 * @author Gregory Morse
 */
public class A372063 extends PairTransformSequence {

  /** Construct the sequence. */
  public A372063() {
    super(1, new A280864(), new A280866(), (n, u, v) -> u.subtract(v));
  }
}
