package irvine.oeis.a327;

import irvine.math.z.Z;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A327528 Quotient of n over the maximum uniform divisor of n.
 * @author Gregory Morse
 */
public class A327528 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A327528() {
    super(1, (k, n) -> Z.valueOf(n).divide(k), new A327526());
  }
}
