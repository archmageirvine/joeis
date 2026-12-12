package irvine.oeis.a259;

import irvine.oeis.a000.A000785;
import irvine.oeis.a005.A005575;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A259096 a(n) = A000785(n) - A005575(n-1).
 * @author Gregory Morse
 */
public class A259096 extends PairTransformSequence {

  /** Construct the sequence. */
  public A259096() {
    super(2, new A000785().skip(), new A005575(), (n, u, v) -> u.subtract(v));
  }
}
