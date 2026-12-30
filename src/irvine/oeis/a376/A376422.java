package irvine.oeis.a376;

import irvine.factor.factor.Jaguar;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a373.A373736;

/**
 * A376422 Numbers m with largest nondivisor k &lt;= m such that rad(k) | m is not powerful, where rad = A007497.
 * @author Gregory Morse
 */
public class A376422 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376422() {
    super(1, 1, new A373736(), k -> k.signum() > 0 && Jaguar.factor(k).minExponent() == 1);
  }
}
