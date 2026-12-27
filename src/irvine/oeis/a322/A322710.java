package irvine.oeis.a322;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A322710 Negative discriminants with form class number 2 (negated).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A322710 extends FiniteSequence {

  /** Construct the sequence. */
  public A322710() {
    super(1, FINITE, new int[0]);
    // All 29 orders, including nonfundamental discriminants.
    for (long d = 3; size() < 29; ++d) {
      if ((-d & 3) <= 1 && LongUtils.classNumber(-d) == 2) {
        add(Z.valueOf(d));
      }
    }
  }
}
