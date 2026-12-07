package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A236835 Numbers that occur in more than one way as results of "downward" remultiplication (N -&gt; GF(2)[X]) of some number.
 * some number.
 * @author Gregory Morse
 */
public class A236835 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A236835() {
    super(1, 0, new A236833(), n -> n.compareTo(Z.ONE) > 0);
  }
}
