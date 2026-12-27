package irvine.oeis.a394;

import irvine.math.cr.CR;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A394087 Decimal expansion of Sum_{k&gt;=1} k * (1/zeta(2*k+2)-1/zeta(2*k)).
 * @author Gregory Morse
 */
public class A394087 extends RapidZetaSum {

  /** Construct the sequence. */
  public A394087() {
    super(0, CR.ZERO, 1, k -> zeta(2 * k + 2).inverse().subtract(zeta(2 * k).inverse()).multiply(k));
  }
}
