package irvine.oeis.a225;

import irvine.math.function.Functions;
import irvine.oeis.a027.A027750;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A225817 Moebius function applied to divisors of n, table read by rows.
 * @author Gregory Morse
 */
public class A225817 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A225817() {
    super(1, new A027750(), Functions.MOBIUS::z);
  }
}
