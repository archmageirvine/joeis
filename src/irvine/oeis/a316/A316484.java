package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A316484 Squares whose arithmetic mean of digits is 4 (i.e., the sum of digits is 4 times the number of digits).
 * @author Gregory Morse
 */
public class A316484 extends FilterSequence {

  /** Construct the sequence. */
  public A316484() {
    super(1, new A000290(), n -> Functions.DIGIT_SUM.l(n) == 4L * Functions.DIGIT_LENGTH.i(n));
  }
}
