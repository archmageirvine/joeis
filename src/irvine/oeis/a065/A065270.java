package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065270 Inverse permutation to A065269.
 * @author Sean A. Irvine
 */
public class A065270 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065270() {
    super(1, new A065269(), Z.ONE);
  }
}
