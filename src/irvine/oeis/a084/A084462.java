package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084462 Inverse permutation to A084461.
 * @author Sean A. Irvine
 */
public class A084462 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084462() {
    super(1, new A084461(), Z.ONE);
  }
}
