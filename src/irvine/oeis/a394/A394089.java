package irvine.oeis.a394;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A394089 Decimal expansion of  Sum_{k&gt;=2} (-1)^k * (1 - 1/zeta(k)).
 * @author Gregory Morse
 */
public class A394089 extends RapidZetaSum {

  /** Construct the sequence. */
  public A394089() {
    super(0, CR.ZERO, 2, k -> CR.ONE.subtract(zeta(k).inverse()).multiply((k & 1) == 0 ? 1 : -1));
  }
}
