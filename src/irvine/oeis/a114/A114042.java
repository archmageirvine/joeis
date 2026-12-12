package irvine.oeis.a114;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a072.A072473;

/**
 * A114042 Numbers n such that A072473(n)=A072473(n+1).
 * @author Gregory Morse
 */
public class A114042 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A114042() {
    super(1, 1, new DifferenceSequence(1, new A072473()), ZERO);
  }
}
