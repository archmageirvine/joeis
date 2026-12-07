package irvine.oeis.a257;

import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A257261 One-based position of the rightmost one in the factorial base representation (A007623) of n, 0 if no one is present.
 * is present.
 * @author Gregory Morse
 */
public class A257261 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A257261() {
    super(0, new A001477(), n -> FactorialBaseDigits.rightmost(n, Z.ONE));
  }
}
