package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a027.A027750;

/**
 * A210208 Triangle read by rows in which row n lists the divisors of n that are prime powers, A000961.
 * @author Gregory Morse
 */
public class A210208 extends FilterSequence {

  /** Construct the sequence. */
  public A210208() {
    super(1, new A027750(), d -> Functions.OMEGA.l(d) <= 1);
  }
}
