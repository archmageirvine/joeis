package irvine.oeis.a308;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A308541 Inverse permutation to A308539.
 * @author Gregory Morse
 */
public class A308541 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A308541() {
    super(1, new A308539(), Z.ONE);
  }
}
