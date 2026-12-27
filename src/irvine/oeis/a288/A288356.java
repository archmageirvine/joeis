package irvine.oeis.a288;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A288356 Strings of 6 digits from 1...9, such that no formula using the single digits in the given order exists that evaluates to 0.
 * @author Georg Fischer, Gregory Morse
 */
public class A288356 extends FiniteSequence {

  A288356(final int n) {
    super(1, FINITE, new Z[0]);
    for (final String s : A288350.rows(n).get(n - 1)) {
      add(new Z(s));
    }
  }

  /** Construct the sequence. */
  public A288356() {
    this(6);
  }
}
