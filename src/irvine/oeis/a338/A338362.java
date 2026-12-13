package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a283.A283312;

/**
 * A338362 Inverse permutation to A283312.
 * @author Gregory Morse
 */
public class A338362 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A338362() {
    super(1, new A283312(), Z.ONE);
  }
}
