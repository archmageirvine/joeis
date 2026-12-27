package irvine.oeis.a141;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A141109 Even numbers 2n such that for every prime p in [n,2n-2], 2n-p is also prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A141109 extends FiniteSequence {

  /** Construct the sequence. */
  public A141109() {
    super(1, FINITE, new Z[0]);
    for (final Z k : new A141340().getInitTerms()) {
      if (k.isEven() && k.compareTo(Z.TWO) > 0) {
        add(k);
      }
    }
  }
}
