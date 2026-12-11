package irvine.oeis.a324;

import irvine.math.function.Functions;
import irvine.oeis.a106.A106316;
import irvine.oeis.transform.SingleTransformSequence;

/**
 * A324045 a(n) = A000010(n) - A106316(n).
 * @author Gregory Morse
 */
public class A324045 extends SingleTransformSequence {

  /** Construct the sequence. */
  public A324045() {
    super(1, (k, n) -> Functions.PHI.z(n).subtract(k), new A106316());
  }
}
