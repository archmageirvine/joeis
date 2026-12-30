package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A154444 Permutation of nonnegative integers: The inverse of A154443.
 * @author Gregory Morse
 */
public class A154444 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A154444() {
    super(0, new A154443(), Z.ZERO);
  }
}
