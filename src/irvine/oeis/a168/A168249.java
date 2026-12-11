package irvine.oeis.a168;

import irvine.oeis.a005.A005117;
import irvine.oeis.a167.A167706;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A168249 n-th single or isolated number minus n-th squarefree number.
 * @author Gregory Morse
 */
public class A168249 extends PairTransformSequence {

  /** Construct the sequence. */
  public A168249() {
    super(1, new A167706(), new A005117(), (n, u, v) -> u.subtract(v));
  }
}
