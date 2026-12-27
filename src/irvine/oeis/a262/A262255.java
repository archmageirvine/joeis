package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A262255 Inverse permutation to A262323.
 * @author Gregory Morse
 */
public class A262255 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A262255() {
    super(1, new A262323(), Z.ONE);
  }
}
