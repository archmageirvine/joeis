package irvine.oeis.a360;

import irvine.math.function.Functions;
import irvine.oeis.a003.A003418;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360283 a(n) = lcm({n! * binomial(n, k) for k = 0..n}).
 * @author Gregory Morse
 */
public class A360283 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A360283() {
    super(0, new A003418().skip(1), (n, v) -> v.multiply(Functions.FACTORIAL.z(n)).divide(n + 1L));
  }
}
