package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347387 The exponent of the first power of 2 reached when starting iterating A347385 from n, where A347385 is Dedekind psi function applied to the odd part of n.
 * Dedekind psi function applied to the odd part of n.
 * @author Gregory Morse
 */
public class A347387 extends LambdaSequence {

  /** Construct the sequence. */
  public A347387() {
    super(1, n -> OddPsiIteration.powerOfTwo(Z.valueOf(n), true));
  }
}
