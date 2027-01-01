package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A309884 Numbers k such that A003132(k^3) = A003132(k), where A003132(n) is the sum of the squares of the digits of n.
 * @author Gregory Morse
 */
public class A309884 extends FilterSequence {

  /** Construct the sequence. */
  public A309884() {
    super(1, new A001477(), n -> Functions.DIGIT_SUM_SQUARES.i(n.pow(3)) == Functions.DIGIT_SUM_SQUARES.i(n));
  }
}
