package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A085164 Inverse permutation to A085163.
 * @author Sean A. Irvine
 */
public class A085164 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A085164() {
    super(0, new A085163(), Z.ZERO);
  }
}
