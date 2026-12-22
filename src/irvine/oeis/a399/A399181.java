package irvine.oeis.a399;

import irvine.math.z.Z;
import irvine.oeis.a379.A379078;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A399181 Absolute values of A379078.
 * @author Gregory Morse
 */
public class A399181 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A399181() {
    super(0, new A379078(), Z::abs);
  }
}
