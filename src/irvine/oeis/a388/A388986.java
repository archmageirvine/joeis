package irvine.oeis.a388;

import irvine.factor.util.EulerianDivisorSums;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A388986
 * @author Gregory Morse
 */
public class A388986 extends FilterSequence {

  /** Construct the sequence. */
  public A388986() {
    super(1, new A000027(), n -> EulerianDivisorSums.averageExcess(n).signum() < 0);
  }
}
