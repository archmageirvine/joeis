package irvine.oeis.a226;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A226093 Inverse permutation to A226077.
 * @author Gregory Morse
 */
public class A226093 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A226093() {
    super(1, new A226077(), Z.ONE);
  }
}
