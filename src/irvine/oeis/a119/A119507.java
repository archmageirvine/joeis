package irvine.oeis.a119;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a016.A016052;

/**
 * A119507 Members of A016052 whose digit sum is three.
 * @author Gregory Morse
 */
public class A119507 extends FilterSequence {

  /** Construct the sequence. */
  public A119507() {
    super(1, new A016052(), n -> Functions.DIGIT_SUM.l(n) == 3);
  }
}
