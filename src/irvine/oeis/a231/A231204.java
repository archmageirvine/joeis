package irvine.oeis.a231;

import irvine.oeis.a000.A000120;
import irvine.oeis.a230.A230877;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A231204 If n = Sum_{i=0..m} c(i)*2^i, c(i) = 0 or 1, then a(n) = Sum_{i=0..m} (m-i)*c(i).
 * @author Gregory Morse
 */
public class A231204 extends PairTransformSequence {

  /** Construct the sequence. */
  public A231204() {
    super(0, new A230877(), new A000120(), (n, u, v) -> u.subtract(v));
  }
}
