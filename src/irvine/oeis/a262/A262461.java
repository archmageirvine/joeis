package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A262461 Inverse permutation to A262460.
 * @author Gregory Morse
 */
public class A262461 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A262461() {
    super(1, new A262460(), Z.ONE);
  }
}
