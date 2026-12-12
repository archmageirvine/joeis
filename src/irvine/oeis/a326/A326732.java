package irvine.oeis.a326;

import irvine.oeis.a000.A000120;
import irvine.oeis.a230.A230877;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A326732 Number of iterations of A326731(x) starting at x = n to reach 0.
 * @author Gregory Morse
 */
public class A326732 extends PairTransformSequence {

  /** Construct the sequence. */
  public A326732() {
    super(0, new A230877(), new A000120(), (n, u, v) -> u.multiply2().subtract(v.square()));
  }
}
