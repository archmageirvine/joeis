package irvine.oeis.a089;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A089870 Permutation of natural numbers induced by the Catalan bijection gma089870 acting on the parenthesizations/binary trees encoded by A014486/A063171.
 * @author Gregory Morse
 */
public class A089870 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A089870() {
    super(0, new A089869(), Z.ZERO);
  }
}
