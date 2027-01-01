package irvine.oeis.a362;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A362753 Decimal expansion of Sum_{k&gt;=1} sin(1/k)/k.
 * @author Gregory Morse
 */
public class A362753 extends RapidZetaSum {

  /** Construct the sequence. */
  public A362753() {
    super(1, CR.ZERO, 0,
      k -> zeta(2 * k + 2).divide(Functions.FACTORIAL.z(2 * k + 1)).multiply((k & 1) == 0 ? 1 : -1));
  }
}
