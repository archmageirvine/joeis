package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A072659 Inverse permutation to A072658.
 * @author Sean A. Irvine
 */
public class A072659 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A072659() {
    super(0, new A072658(), Z.ZERO);
  }
}
