package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065264 Inverse permutation to A065263.
 * @author Sean A. Irvine
 */
public class A065264 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065264() {
    super(1, new A065263(), Z.ONE);
  }
}
