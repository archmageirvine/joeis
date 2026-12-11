package irvine.oeis.a353;

import irvine.oeis.a000.A000203;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A353784 a(n) = sigma(n) / LCM_{p^e||n} sigma(p^e), where n = Product_{p^e||n}, with each p^e the maximal power of prime p that divides n.
 * @author Gregory Morse
 */
public class A353784 extends PairTransformSequence {

  /** Construct the sequence. */
  public A353784() {
    super(1, new A000203(), new A353783(), (n, u, v) -> u.divide(v));
  }
}
