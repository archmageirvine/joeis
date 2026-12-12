package irvine.oeis.a179;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a108.A108971;

/**
 * A179977 Inverse permutation to A108971.
 * @author Gregory Morse
 */
public class A179977 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A179977() {
    super(1, new A108971(), Z.ONE);
  }
}
