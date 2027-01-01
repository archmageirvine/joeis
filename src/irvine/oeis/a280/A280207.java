package irvine.oeis.a280;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A280207 Decimal expansion of x such that tan(Pi/x) + sin(Pi/x)*cos(Pi/x) = 2*Pi/x.
 * @author Gregory Morse
 */
public class A280207 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A280207() {
    super(1, CR.THREE, CR.valueOf(3.5),
      x -> CR.PI.divide(x).tan().add(CR.TAU.divide(x).sin().divide(2)).subtract(CR.TAU.divide(x)));
  }
}
