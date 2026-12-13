package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084498 Inverse permutation to A084497.
 * @author Sean A. Irvine
 */
public class A084498 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084498() {
    super(1, new A084497(), Z.ONE);
  }
}
