package irvine.oeis.a382;

import irvine.math.cr.CR;
import irvine.math.function.Functions;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.RapidZetaSum;

/**
 * A382236 Decimal expansion of the multiple prime zeta value primezetamult(2, 2, 2).
 * @author Gregory Morse
 */
public class A382236 extends DecimalExpansionSequence {

  private static final class PrimeZeta extends RapidZetaSum {
    private PrimeZeta(final int s) {
      super(0, CR.ZERO, 1, k -> {
        final int mu = Functions.MOBIUS.i(k);
        return mu == 0 ? CR.ZERO : zeta(k * s).log().multiply(mu).divide(k);
      });
    }
  }

  private static final CR P2 = new PrimeZeta(2).getCR();

  /** Construct the sequence. */
  public A382236() {
    super(0, P2.multiply(P2.square().subtract(new PrimeZeta(4).getCR().multiply(3))).add(new PrimeZeta(6).getCR().multiply(2)).divide(6));
  }
}
