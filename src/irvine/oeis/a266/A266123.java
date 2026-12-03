package irvine.oeis.a266;

import irvine.math.z.Z;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.FactorialBaseDigits;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266123 Decrement by 1 all digits &gt; 1 in factorial base representation of n and then shift it one digit right.
 * @author Gregory Morse
 */
public class A266123 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266123() {
    super(0, new A001477(), n -> FactorialBaseDigits.shiftRight(n, (d, p) -> d.compareTo(Z.ONE) > 0 ? d.subtract(1) : d));
  }
}
