package irvine.oeis.a252;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A252002 Inverse permutation to A252001.
 * @author Gregory Morse
 */
public class A252002 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A252002() {
    super(1, new A252001(), Z.ONE);
  }
}
