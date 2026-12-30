package irvine.oeis.a273;

import irvine.math.z.Z;
import irvine.oeis.a187.A187202;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A273133 a(n) = n minus the bottom entry of the difference table of the divisors of n.
 * @author Gregory Morse
 */
public class A273133 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A273133() {
    super(1, new A187202(), (n, t) -> Z.valueOf(n).subtract(t));
  }
}
