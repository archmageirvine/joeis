package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A085172 Inverse permutation to A085171.
 * @author Sean A. Irvine
 */
public class A085172 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A085172() {
    super(0, new A085171(), Z.ZERO);
  }
}
