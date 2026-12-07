package irvine.oeis.a236;

import irvine.oeis.FilterPositionSequence;

/**
 * A236841 Numbers that occur as results of downward remultiplication (N -&gt; GF(2)[X]) of some number; A234741 sorted and duplicates removed.
 * sorted and duplicates removed.
 * @author Gregory Morse
 */
public class A236841 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A236841() {
    super(1, 0, new A236833(), n -> !n.isZero());
  }
}
