package irvine.oeis.a362;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A362752 Decimal expansion of Sum_{k&gt;=1} (1/k - sin(1/k)).
 * @author Gregory Morse
 */
public class A362752 extends RapidZetaSum {

  /** Construct the sequence. */
  public A362752() {
    super(0, CR.ZERO, 1,
      k -> zeta(2 * k + 1).divide(Functions.FACTORIAL.z(2 * k + 1)).multiply((k & 1) == 1 ? 1 : -1));
  }
}
