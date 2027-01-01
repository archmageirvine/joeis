package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A246768 Decimal expansion of Sum_{k &gt;= 1} log(1 + 1/2^k), a digital tree search constant.
 * @author Gregory Morse
 */
public class A246768 extends RapidRealSum {

  /** Construct the sequence. */
  public A246768() {
    super(0, 1, false,
      k -> CR.ONE.shiftRight(k).add(1).log());
  }
}
