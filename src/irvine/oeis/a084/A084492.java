package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084492 Inverse permutation to A084491.
 * @author Sean A. Irvine
 */
public class A084492 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084492() {
    super(1, new A084491(), Z.ONE);
  }
}
