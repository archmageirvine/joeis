package irvine.oeis.a375;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A375759 Inverse permutation to A375758.
 * @author Gregory Morse
 */
public class A375759 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A375759() {
    super(1, new A375758(), Z.ONE);
  }
}
