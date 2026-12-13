package irvine.oeis.a056;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A056018 Inverse permutation to A056017.
 * @author Sean A. Irvine
 */
public class A056018 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A056018() {
    super(0, new A056017(), Z.ZERO);
  }
}
