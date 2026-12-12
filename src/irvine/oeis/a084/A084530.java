package irvine.oeis.a084;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A084530 Inverse permutation to A084499.
 * @author Sean A. Irvine
 */
public class A084530 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A084530() {
    super(1, new A084499(), Z.ONE);
  }
}

