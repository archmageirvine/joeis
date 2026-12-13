package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084454 Inverse permutation to A084453.
 * @author Sean A. Irvine
 */
public class A084454 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084454() {
    super(1, new A084453(), Z.ONE);
  }
}
