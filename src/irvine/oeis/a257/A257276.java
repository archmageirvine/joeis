package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A257276 Inverse permutation of A257277 (least unused number having a digit that divides the previous term).
 * @author Gregory Morse
 */
public class A257276 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A257276() {
    super(0, new A257277(), Z.ZERO);
  }
}
