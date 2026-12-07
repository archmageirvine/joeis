package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347386 Number of iterations of A347385 (Dedekind psi function applied to the odd part of n) needed to reach a power of 2.
 * power of 2.
 * @author Gregory Morse
 */
public class A347386 extends LambdaSequence {

  /** Construct the sequence. */
  public A347386() {
    super(1, n -> OddPsiIteration.powerOfTwo(Z.valueOf(n), false));
  }
}
