package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.base.JacobsthalRepresentations;

/**
 * A265745 a(n) is the number of Jacobsthal numbers (A001045) needed to sum to n using the greedy algorithm.
 * @author Gregory Morse
 */
public class A265745 extends LambdaSequence {

  /** Construct the sequence. */
  public A265745() {
    super(0, n -> JacobsthalRepresentations.greedy(Z.valueOf(n), 1));
  }
}
