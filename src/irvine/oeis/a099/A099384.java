package irvine.oeis.a099;

import irvine.math.z.Z;
import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a007.A007416;
import irvine.oeis.transform.EulerTransform;
import irvine.oeis.transform.PairTransformSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A099384 Number of partitions of n into distinct minimal numbers.
 * @author Gregory Morse
 */
public class A099384 extends EulerTransform {
  /** Construct the sequence. */
  public A099384() {
    // Each allowed m contributes (1 - x^(2*m))/(1 - x^m).
    super(new PairTransformSequence(1,
      new CharacteristicFunction(new A007416()),
      new CharacteristicFunction(new SimpleTransformSequence(new A007416(), Z::multiply2)),
      (n, u, v) -> u.subtract(v)), 1);
  }
}
