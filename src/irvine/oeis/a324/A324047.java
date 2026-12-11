package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.a106.A106316;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A324047 a(n) = A000203(n) - A106316(n).
 * @author Gregory Morse
 */
public class A324047 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A324047() {
    super(1, (k, n) -> Functions.SIGMA1.z(n).subtract(k), new A106316());
  }
}
