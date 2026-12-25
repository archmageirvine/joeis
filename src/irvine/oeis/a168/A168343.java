package irvine.oeis.a168;

import irvine.oeis.a000.A000027;
import irvine.oeis.a167.A167706;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A168343 n-th single or isolated number minus n.
 * @author Gregory Morse
 */
public class A168343 extends PairTransformSequence {
  /** Construct the sequence. */
  public A168343() {
    super(1, new A167706(), new A000027(), (n, u, v) -> u.subtract(v));
  }
}
