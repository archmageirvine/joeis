package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a027.A027568;

/**
 * A102349 Numbers n such that binomial(n+1,2) is in A027568.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A102349 extends FiniteSequence {

  /** Construct the sequence. */
  public A102349() {
    super(1, FINITE, new Z[0]);
    for (final Z t : new A027568().getInitTerms()) {
      add(t.shiftLeft(3).add(1).sqrt().divide2());
    }
  }
}
