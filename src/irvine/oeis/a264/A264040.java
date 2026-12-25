package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A264040 Number of possible permutations of the n X n generalization of the sliding block 15-puzzle.
 * @author Gregory Morse
 */
public class A264040 extends LambdaSequence {

  /** Construct the sequence. */
  public A264040() {
    super(1, n -> (Z.valueOf(n).equals(Z.valueOf(1)) ? new Q(Z.valueOf(1)) : new Q(Functions.FACTORIAL.z(Z.valueOf(n).pow(2)), 2)).toZ());
  }
}
