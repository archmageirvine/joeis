package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065578 Inverse permutation to A065561.
 * @author Sean A. Irvine
 */
public class A065578 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065578() {
    super(1, new A065561(), Z.ONE);
  }
}
