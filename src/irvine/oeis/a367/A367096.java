package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a027.A027750;

/**
 * A367096 Irregular triangle read by rows where row n lists the semiprime divisors of n. Alternatively, row n lists the semiprime divisors of A002808(n).
 * @author Gregory Morse
 */
public class A367096 extends FilterSequence {

  /** Construct the sequence. */
  public A367096() {
    super(1, new A027750(), d -> Functions.BIG_OMEGA.l(d) == 2);
  }
}
