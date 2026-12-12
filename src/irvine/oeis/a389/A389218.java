package irvine.oeis.a389;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A389218 a(n) = A325978(A228058(n)).
 * @author Gregory Morse
 */
public class A389218 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A389218() {
    super(1, new A228058(), EulerianDivisorSums::averageComplement);
  }
}
