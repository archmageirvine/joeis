package irvine.oeis.a247;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A247916 Numbers k such that A247914(k+1) = A247914(k) + 2.
 * @author Gregory Morse
 */
public class A247916 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247916() {
    super(1, 1, new DifferenceSequence(new A247914()), Z.TWO::equals);
  }
}
