package irvine.oeis.a349;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;

/**
 * A349499 Numbers k such that A349474(k) = A349474(k+1).
 * @author Gregory Morse
 */
public class A349499 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A349499() {
    super(1, 1, new DifferenceSequence(new A349474()), Z::isZero);
  }
}
