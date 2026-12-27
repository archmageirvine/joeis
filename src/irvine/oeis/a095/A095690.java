package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a075.A075618;

/**
 * A095690 Permutation of natural numbers inverse to A075618.
 * @author Gregory Morse
 */
public class A095690 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A095690() {
    super(1, new A075618(), Z.ONE);
  }
}
