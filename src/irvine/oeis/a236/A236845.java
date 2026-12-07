package irvine.oeis.a236;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A236845 Numbers that occur in more than one way as results of "upward" remultiplication (GF(2)[X] -&gt; N) of some number.
 * some number.
 * @author Gregory Morse
 */
public class A236845 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A236845() {
    super(1, 0, new A236853(), n -> n.compareTo(Z.ONE) > 0);
  }
}
