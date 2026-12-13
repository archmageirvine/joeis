package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084466 Inverse permutation to A084455.
 * @author Sean A. Irvine
 */
public class A084466 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084466() {
    super(1, new A084455(), Z.ONE);
  }
}
