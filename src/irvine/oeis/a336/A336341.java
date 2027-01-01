package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A336341 a(n) = (1/2)A336339(n).
 * @author Gregory Morse
 */
public class A336341 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A336341() {
    super(1, new A336339(), Z::divide2);
  }
}
