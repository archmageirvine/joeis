package irvine.oeis.a281;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;
import irvine.oeis.a280.A280985;

/**
 * A281117 Inverse permutation to A280985.
 * @author Gregory Morse
 */
public class A281117 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A281117() {
    super(1, new A280985(), Z.ONE);
  }
}
