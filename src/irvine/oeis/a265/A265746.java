package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A265746 Jacobsthal greedy base (A265747) interpreted as base-3 numbers, then shown in decimal.
 * @author Gregory Morse
 */
public class A265746 extends LambdaSequence {

  /** Construct the sequence. */
  public A265746() {
    super(0, n -> JacobsthalRepresentations.greedy(Z.valueOf(n), 3));
  }
}
