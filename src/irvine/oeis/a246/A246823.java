package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.math.cr.LambertW;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A246823 Decimal expansion of the asymptotic cost of the minimum edge cover in a complete bipartite graph with independent exponentially distributed edge costs.
 * @author Gregory Morse
 */
public class A246823 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A246823() {
    super(1, LambertW.principal(CR.ONE).add(CR.ONE).square().subtract(CR.ONE));
  }
}
