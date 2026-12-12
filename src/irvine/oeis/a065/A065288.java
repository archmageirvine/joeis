package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065288 Inverse permutation to A065287.
 * @author Sean A. Irvine
 */
public class A065288 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065288() {
    super(1, new A065287(), Z.ONE);
  }
}
