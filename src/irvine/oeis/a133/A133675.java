package irvine.oeis.a133;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A133675 Negative discriminants with form class number 1 (negated).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A133675 extends FiniteSequence {

  /** Construct the sequence. */
  public A133675() {
    super(1, FINITE, new Z[0]);
    // Include nonfundamental discriminants (Cox, Theorem 7.30).
    for (long d = 3; d <= 163; ++d) {
      if (((-d & 3) <= 1) && LongUtils.classNumber(-d) == 1) {
        add(Z.valueOf(d));
      }
    }
  }
}
