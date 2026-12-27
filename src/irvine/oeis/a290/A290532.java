package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.oeis.a027.A027750;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A290532 Irregular triangle read by rows in which row n lists the number of divisors of each divisor of n.
 * @author Gregory Morse
 */
public class A290532 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A290532() {
    super(1, new A027750(), Functions.SIGMA0::z);
  }
}
