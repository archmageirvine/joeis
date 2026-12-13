package irvine.oeis.a389;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.FilterSequence;
import irvine.oeis.a228.A228058;

/**
 * A389219
 * @author Gregory Morse
 */
public class A389219 extends FilterSequence {

  /** Construct the sequence. */
  public A389219() {
    super(1, new A228058(), n -> EulerianDivisorSums.averageComplement(n).signum() <= 0);
  }
}
