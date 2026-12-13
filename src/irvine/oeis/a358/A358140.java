package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A358140 Inverse permutation to A358121.
 * @author Gregory Morse
 */
public class A358140 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A358140() {
    super(1, new A358121(), Z.ONE);
  }
}
