package irvine.oeis.a171;

import irvine.oeis.a140.A140475;
import irvine.oeis.a167.A167707;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A171384 a(n) = A140475(n) - A167707(n).
 * @author Gregory Morse
 */
public class A171384 extends PairTransformSequence {

  /** Construct the sequence. */
  public A171384() {
    super(1, new A140475(), new A167707(), (n, u, v) -> u.subtract(v));
  }
}
