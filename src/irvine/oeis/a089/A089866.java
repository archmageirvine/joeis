package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A089866 Permutation of natural numbers induced by Catalan Automorphism *A089866 acting on the parenthesizations/binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089866 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A089866() {
    super(0, new A089865(), Z.ZERO);
  }
}
