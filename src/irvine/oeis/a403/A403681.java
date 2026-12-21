package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005060;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403681 Number of divisors of 5^n - 4^n.
 * @author Gregory Morse
 */
public class A403681 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403681() {
    super(1, new A005060().skip(1), v -> Functions.TAU.z(v));
  }
}
