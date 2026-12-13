package irvine.oeis.a072;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A072009 Inverse of permutation A072007.
 * @author Sean A. Irvine
 */
public class A072009 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A072009() {
    super(0, new A072007(), Z.ZERO);
  }
}
