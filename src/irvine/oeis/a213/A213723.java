package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A213723 a(n) = smallest natural number x such that x=n+A000120(x), otherwise zero.
 * @author Gregory Morse
 */
public class A213723 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A213723() {
    super(0, new A213714(), Z::multiply2);
  }
}
