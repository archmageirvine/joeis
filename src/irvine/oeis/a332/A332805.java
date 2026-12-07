package irvine.oeis.a332;

import irvine.math.function.Functions;
import irvine.oeis.a000.A000040;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A332805 a(n) = A000720(A332806(n)).
 * @author Gregory Morse
 */
public class A332805 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A332805() {
    super(1, new A332808(), new A000040(), (n, v) -> Functions.PRIME_PI.z(v));
  }
}
