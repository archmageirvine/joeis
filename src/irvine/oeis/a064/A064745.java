package irvine.oeis.a064;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A064745 Inverse permutation to A064736.
 * @author Sean A. Irvine
 */
public class A064745 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A064745() {
    super(1, new A064736(), Z.ONE);
  }
}

