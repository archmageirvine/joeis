package irvine.oeis.a254;

import irvine.oeis.a213.A213709;
import irvine.oeis.a255.A255071;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A254119 a(n) = A213709(n) - A255071(n).
 * @author Gregory Morse
 */
public class A254119 extends PairTransformSequence {

  /** Construct the sequence. */
  public A254119() {
    super(1, new A213709().skip(), new A255071(), (n, u, v) -> u.subtract(v));
  }
}
