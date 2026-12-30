package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005117;

/**
 * A375930 Numbers k such that A005117(k+1) - A005117(k) &gt; 1. In other words, the k-th squarefree number is more than 1 less than the next.
 * @author Gregory Morse
 */
public class A375930 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375930() {
    super(1, 1, new DifferenceSequence(new A005117()), d -> d.compareTo(Z.ONE) > 0);
  }
}
