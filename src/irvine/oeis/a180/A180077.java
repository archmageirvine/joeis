package irvine.oeis.a180;

import irvine.math.z.Z;
import irvine.oeis.PermutationInverseSequence;

/**
 * A180077 Inverse permutation to A180076.
 * @author Gregory Morse
 */
public class A180077 extends PermutationInverseSequence {

  /** Construct the sequence. */
  public A180077() {
    super(0, new A180076(), Z.ZERO);
  }
}
