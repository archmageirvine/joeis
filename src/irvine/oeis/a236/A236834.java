package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A236834 Numbers that do not occur as results of "downward" remultiplication (N -&gt; GF(2)[X]) of any number; numbers not present in A234741.
 * numbers not present in A234741.
 * @author Gregory Morse
 */
public class A236834 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A236834() {
    super(1, 0, new A236833(), Z::isZero);
  }
}
