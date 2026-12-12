package irvine.oeis.a358;

import irvine.oeis.a333.A333766;
import irvine.oeis.a333.A333768;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A358138 Difference between maximum and minimum part in the n-th composition in standard order.
 * @author Gregory Morse
 */
public class A358138 extends PairTransformSequence {

  /** Construct the sequence. */
  public A358138() {
    super(1, new A333766().skip(), new A333768().skip(), (n, u, v) -> u.subtract(v));
  }
}
