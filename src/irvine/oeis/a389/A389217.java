package irvine.oeis.a389;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389217 a(n) = A325977(A228058(n)).
 * @author Gregory Morse
 */
public class A389217 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389217() {
    super(1, new A228058(), EulerianDivisorSums::averageExcess);
  }
}
