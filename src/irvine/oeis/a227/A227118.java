package irvine.oeis.a227;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a184.A184992;

/**
 * A227118 Inverse permutation to A184992.
 * @author Gregory Morse
 */
public class A227118 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A227118() {
    super(1, new A184992(), Z.ONE);
  }
}
