package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A085168 Inverse permutation to A085167.
 * @author Sean A. Irvine
 */
public class A085168 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A085168() {
    super(0, new A085167(), Z.ZERO);
  }
}
