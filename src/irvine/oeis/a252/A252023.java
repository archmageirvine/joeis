package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A252023 Inverse permutation to A252022.
 * @author Gregory Morse
 */
public class A252023 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A252023() {
    super(1, new A252022(), Z.ONE);
  }
}
