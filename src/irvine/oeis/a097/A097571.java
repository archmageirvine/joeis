package irvine.oeis.a097;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a001.A001219;

/**
 * A097571 Numbers n such that triangular number t(n) (see A000217) = n(n+1)/2 is a product of three consecutive integers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A097571 extends FiniteSequence {

  /** Construct the sequence. */
  public A097571() {
    super(1, FINITE, new Z[0]);
    for (final Z t : new A001219().getInitTerms()) {
      add(t.shiftLeft(3).add(1).sqrt().divide2());
    }
  }
}
