package irvine.oeis.a319;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A319499 Inverse permutation to A319268.
 * @author Gregory Morse
 */
public class A319499 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A319499() {
    super(1, new A319268(), Z.ONE);
  }
}
