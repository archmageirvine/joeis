package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065650 Inverse permutation to A065649.
 * @author Sean A. Irvine
 */
public class A065650 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065650() {
    super(0, new A065649(), Z.ZERO);
  }
}
