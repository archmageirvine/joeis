package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.oeis.RecordSequence;
import irvine.oeis.a194.A194217;

/**
 * A182366 Records in A194217.
 * @author Gregory Morse
 */
public class A182366 extends RecordSequence {

  /** Construct the sequence. */
  public A182366() {
    super(1, new A194217(), Z.ZERO, false);
  }
}
