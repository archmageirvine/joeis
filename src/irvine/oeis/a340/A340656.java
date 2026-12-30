package irvine.oeis.a340;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A340656 Numbers without a twice-balanced factorization.
 * @author Gregory Morse
 */
public class A340656 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A340656() {
    super(1, 1, new A340655(), Z::isZero);
  }
}
