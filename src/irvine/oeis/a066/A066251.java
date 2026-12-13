package irvine.oeis.a066;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A066251 Inverse permutation to A066250.
 * @author Sean A. Irvine
 */
public class A066251 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A066251() {
    super(1, new A066250(), Z.ONE);
  }
}
