package irvine.oeis.a173;

import irvine.oeis.a130.A130665;
import irvine.oeis.a160.A160120;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A173066 a(n) = A130665(n-1) - A160120(n).
 * @author Gregory Morse
 */
public class A173066 extends PairTransformSequence {

  /** Construct the sequence. */
  public A173066() {
    super(1, new A130665(), new A160120().skip(), (n, u, v) -> u.subtract(v));
  }
}
