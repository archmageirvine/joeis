package irvine.oeis.a322;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A322167 Decimal expansion of asymptotic probability of success in the returning secretary problem.
 * @author Gregory Morse
 */
public class A322167 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A322167() {
    super(0, value(new A322166().getCR()));
  }

  private static CR value(final CR x) {
    final CR y = CR.ONE.subtract(x).sqrt();
    return y.multiply(6).add(x.multiply(4)).subtract(4).add(y.multiply(2).add(x).subtract(2).multiply(x.log())).divide(3);
  }
}
