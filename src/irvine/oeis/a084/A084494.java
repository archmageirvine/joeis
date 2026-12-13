package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084494 Inverse permutation to A084493.
 * @author Sean A. Irvine
 */
public class A084494 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084494() {
    super(1, new A084493(), Z.ONE);
  }
}
