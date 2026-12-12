package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065579 Inverse permutation to A065562.
 * @author Sean A. Irvine
 */
public class A065579 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065579() {
    super(1, new A065562(), Z.ONE);
  }
}
