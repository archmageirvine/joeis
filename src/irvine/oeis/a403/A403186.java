package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.oeis.a005.A005059;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A403186 Number of divisors of (5^n - 3^n)/2.
 * @author Gregory Morse
 */
public class A403186 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A403186() {
    super(1, new A005059().skip(1), v -> Functions.TAU.z(v));
  }
}
