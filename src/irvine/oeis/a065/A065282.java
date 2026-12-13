package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065282 Inverse permutation to A065281.
 * @author Sean A. Irvine
 */
public class A065282 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065282() {
    super(1, new A065281(), Z.ONE);
  }
}
