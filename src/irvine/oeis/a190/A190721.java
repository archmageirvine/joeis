package irvine.oeis.a190;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a055.A055778;

/**
 * A190721 Numbers k such that A055778(k) = A055778(k-1).
 * @author Gregory Morse
 */
public class A190721 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A190721() {
    super(1, 1, new DifferenceSequence(1, new A055778()), ZERO);
  }
}
