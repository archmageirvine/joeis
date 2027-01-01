package irvine.oeis.a227;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidRealSum;

/**
 * A227336 Decimal expansion of Sum_{k&gt;=1} exp(-k^2)/k.
 * @author Gregory Morse
 */
public class A227336 extends RapidRealSum {

  /** Construct the sequence. */
  public A227336() {
    super(0, 1, true,
      k -> CR.valueOf(-(long) k * k).exp().divide(k));
  }
}
