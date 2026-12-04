package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266193 Decrement by 1 all maximal digits in factorial base representation of n and then shift it one digit right.
 * right.
 * @author Gregory Morse
 */
public class A266193 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266193() {
    super(0, new A001477(), n -> FactorialBaseDigits.shiftRight(n, (d, p) -> d.equals(Z.valueOf(p)) ? d.subtract(1) : d));
  }
}
