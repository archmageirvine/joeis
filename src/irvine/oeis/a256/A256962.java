package irvine.oeis.a256;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a005.A005210;

/**
 * A256962 Numbers n such that A005210(n) = A005210(n-1).
 * @author Gregory Morse
 */
public class A256962 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A256962() {
    super(1, 2, new DifferenceSequence(2, new A005210()), ZERO);
  }
}
