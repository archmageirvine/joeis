package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197759 Decimal expansion of the maximum of (cos(x))^2+(sin(4x))^2.
 * @author Gregory Morse
 */
public class A197759 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197759() {
    super(1, value(new A197758().getCR()));
  }

  private static CR value(final CR x) {
    return x.cos().square().add(x.multiply(CR.FOUR).sin().square());
  }
}
