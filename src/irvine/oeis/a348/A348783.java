package irvine.oeis.a348;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A348783 Let c(i) be the number of times the digit i appears in n, for 0 &lt;= i &lt;= 9; then a(n) is the concatenation of c(9) c(8) ... c(1) c(0), with leading 0's omitted.
 * @author Gregory Morse
 */
public class A348783 extends LambdaSequence {

  /** Construct the sequence. */
  public A348783() {
    super(0, n -> DigitEdits.digitTally(n, true));
  }
}
