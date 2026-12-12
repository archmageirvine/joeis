package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a298.A298196;

/**
 * A304872 Inverse permutation to A298196.
 * @author Gregory Morse
 */
public class A304872 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A304872() {
    super(1, new A298196(), Z.ONE);
  }
}
