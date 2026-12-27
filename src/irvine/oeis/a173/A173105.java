package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a002.A002267;

/**
 * A173105 The 15 supersingular primes written in octal.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A173105 extends FiniteSequence {

  /** Construct the sequence. */
  public A173105() {
    super(1, FINITE, new Z[0]);
    for (final Z p : new A002267().getInitTerms()) {
      add(new Z(p.toString(8)));
    }
  }
}
