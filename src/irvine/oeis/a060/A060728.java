package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a215.A215795;

/**
 * A060728 Numbers k such that Ramanujan's equation x^2 + 7 = 2^k has an integer solution.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A060728 extends FiniteSequence {

  /** Construct the sequence. */
  public A060728() {
    super(1, FINITE, new Z[0]);
    for (final Z k : new A215795().getInitTerms()) {
      add(k.add(3));
    }
  }
}
