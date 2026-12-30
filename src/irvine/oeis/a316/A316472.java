package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A316472 Inverse permutation to A316385.
 * @author Gregory Morse
 */
public class A316472 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A316472() {
    super(1, new A316385(), Z.ONE);
  }
}
