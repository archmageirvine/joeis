package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A089868 Permutation of natural numbers induced by the Catalan bijection gma089868 acting on the parenthesizations/binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089868 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A089868() {
    super(0, new A089867(), Z.ZERO);
  }
}
