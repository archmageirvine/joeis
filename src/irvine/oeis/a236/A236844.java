package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A236844 Numbers that do not occur as results of "upward" remultiplication (GF(2)[X] -&gt; N) of any number; numbers not present in A234742.
 * numbers not present in A234742.
 * @author Gregory Morse
 */
public class A236844 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A236844() {
    super(1, 0, new A236853(), Z::isZero);
  }
}
