package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a361.A361102;

/**
 * A375928 Positions of adjacent non-prime-powers (exclusive) differing by more than 1.
 * @author Gregory Morse
 */
public class A375928 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A375928() {
    super(1, 1, new DifferenceSequence(new A361102()), d -> d.compareTo(Z.ONE) > 0);
  }
}
