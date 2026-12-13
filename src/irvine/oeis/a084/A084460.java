package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084460 Inverse permutation to A084459.
 * @author Sean A. Irvine
 */
public class A084460 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084460() {
    super(1, new A084459(), Z.ONE);
  }
}
