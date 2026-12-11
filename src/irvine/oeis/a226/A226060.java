package irvine.oeis.a226;

import irvine.oeis.a213.A213709;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A226060 First differences of A213709.
 * @author Gregory Morse
 */
public class A226060 extends PairTransformSequence {

  /** Construct the sequence. */
  public A226060() {
    super(0, new A213709(), new A213709().skip(), (n, u, v) -> v.subtract(u));
  }
}
