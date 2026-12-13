package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A072657 Inverse permutation to A072656.
 * @author Sean A. Irvine
 */
public class A072657 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A072657() {
    super(0, new A072656(), Z.ZERO);
  }
}
