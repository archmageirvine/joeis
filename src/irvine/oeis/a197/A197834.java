package irvine.oeis.a197;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A197834 Decimal expansion of the first local maximum of (cos(x))^2+(sin(3*Pi*x))^2 at x &gt; 0.
 * @author Gregory Morse
 */
public class A197834 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A197834() {
    super(1, value(new A197833().getCR()));
  }

  private static CR value(final CR x) {
    return x.cos().square().add(x.multiply(CR.PI.multiply(3)).sin().square());
  }
}
