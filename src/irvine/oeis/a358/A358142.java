package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A358142 Inverse permutation to A358123.
 * @author Gregory Morse
 */
public class A358142 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A358142() {
    super(1, new A358123(), Z.ONE);
  }
}
