package irvine.oeis.a065;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A065276 The inverse permutation to A065275.
 * @author Sean A. Irvine
 */
public class A065276 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A065276() {
    super(1, new A065275(), Z.ONE);
  }
}
