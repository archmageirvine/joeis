package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336340 a(n) = (1/2)A336338(n).
 * @author Gregory Morse
 */
public class A336340 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A336340() {
    super(1, new A336338(), Z::divide2);
  }
}
