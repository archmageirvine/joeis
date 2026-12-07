package irvine.oeis.a099;

import irvine.oeis.CharacteristicFunction;
import irvine.oeis.a007.A007416;
import irvine.oeis.transform.EulerTransform;

/**
 * A099383 Number of partitions of n into minimal numbers.
 * @author Georg Fischer
 */
public class A099383 extends EulerTransform {
  /** Construct the sequence. */
  public A099383() {
    super(new CharacteristicFunction(new A007416()), 1);
  }
}
