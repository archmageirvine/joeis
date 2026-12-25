package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A265747 Numbers written in Jacobsthal greedy base.
 * @author Gregory Morse
 */
public class A265747 extends LambdaSequence {

  /** Construct the sequence. */
  public A265747() {
    super(0, n -> JacobsthalRepresentations.greedy(Z.valueOf(n), 10));
  }
}
