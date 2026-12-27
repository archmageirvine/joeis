package irvine.oeis.a390;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A390067 Decimal expansion of Sum_{k&gt;=2} (-1)^k * zeta(k) / (4^k * (k+1)).
 * @author Gregory Morse
 */
public class A390067 extends RapidZetaSum {

  /** Construct the sequence. */
  public A390067() {
    super(0, CR.ZERO, 2, k -> zeta(k).shiftRight(2 * k).divide(k + 1).multiply((k & 1) == 0 ? 1 : -1));
  }
}
