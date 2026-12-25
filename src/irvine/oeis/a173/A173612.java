package irvine.oeis.a173;

import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A173612 Odd bisection of A173610.
 * @author Gregory Morse
 */
public class A173612 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A173612() {
    super(0, new A173611(), Z::square);
  }
}
