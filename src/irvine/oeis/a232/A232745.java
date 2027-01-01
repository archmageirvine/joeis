package irvine.oeis.a232;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a055.A055881;

/**
 * A232745 Numbers k for which the largest m such that m! divides k is even.
 * @author Gregory Morse
 */
public class A232745 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A232745() {
    super(1, 1, new A055881(), Z::isEven);
  }
}
