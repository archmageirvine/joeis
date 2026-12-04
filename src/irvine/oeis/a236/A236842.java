package irvine.oeis.a236;

import irvine.oeis.FilterPositionSequence;

/**
 * A236842 Numbers that occur as results of remultiplication (GF(2)[X] -&gt; N) of some number; A234742 sorted and duplicates removed.
 * duplicates removed.
 * @author Gregory Morse
 */
public class A236842 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A236842() {
    super(1, 0, new A236853(), n -> !n.isZero());
  }
}
