package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.RecordSequence;

/**
 * A163896 Record values of A163894.
 * @author Gregory Morse
 */
public class A163896 extends RecordSequence {

  /** Construct the sequence. */
  public A163896() {
    super(0, new A163894(), Z.NEG_ONE);
  }
}
