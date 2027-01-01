package irvine.oeis.a258;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000032;

/**
 * A258740 Lucas numbers whose sum of decimal digits is greater than its index.
 * @author Gregory Morse
 */
public class A258740 extends FilterSequence {

  /** Construct the sequence. */
  public A258740() {
    super(1, new A000032(), (k, n) -> k > 0 && Functions.DIGIT_SUM.l(n) > k);
  }
}
