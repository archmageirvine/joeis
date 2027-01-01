package irvine.oeis.a336;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A336003 Decimal expansion of the number u such that the arclength on y = e^x from (0,1) to (u, e^u) is 1.
 * @author Gregory Morse
 */
public class A336003 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A336003() {
    super(0, CR.valueOf(0.5), CR.ONE,
      x -> x.multiply(2).exp().add(1).sqrt().subtract(CR.SQRT2).add(x)
        .add(CR.SQRT2.add(1).divide(x.multiply(2).exp().add(1).sqrt().add(1)).log()).subtract(1));
  }
}
