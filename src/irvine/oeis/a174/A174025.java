package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a003.A003100;

/**
 * A174025 Inverse permutation to A003100.
 * @author Georg Fischer
 */
public class A174025 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A174025() {
    super(0, new A003100(), Z.ZERO);
  }
}
