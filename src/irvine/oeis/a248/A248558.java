package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.a001.A001113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A248558 Squares of the digits of the decimal expansion of e.
 * @author Gregory Morse
 */
public class A248558 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A248558() {
    super(1, new A001113(), Z::square);
  }
}
