package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084496 Inverse permutation to A084495.
 * @author Sean A. Irvine
 */
public class A084496 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084496() {
    super(1, new A084495(), Z.ONE);
  }
}
