package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a084.A084385;

/**
 * A261351 Inverse permutation to A084385.
 * @author Gregory Morse
 */
public class A261351 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A261351() {
    super(1, new A084385(), Z.ONE);
  }
}
