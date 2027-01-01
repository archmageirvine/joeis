package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A284885 (A284883)/2.
 * @author Gregory Morse
 */
public class A284885 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A284885() {
    super(1, new A284883(), Z::divide2);
  }
}
