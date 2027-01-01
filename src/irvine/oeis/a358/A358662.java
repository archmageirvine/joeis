package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A358662 Decimal expansion of the solution to (1 - (x + 1)^(x^2 - 1))/x = (1 - (x - 1)^x)/(x - 2).
 * @author Gregory Morse
 */
public class A358662 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A358662() {
    super(1, CR.valueOf(1.375), CR.valueOf(1.5),
      x -> x.add(1).pow(x.square().subtract(1)).subtract(1).divide(x)
        .subtract(x.subtract(1).pow(x).subtract(1).divide(x.subtract(2))));
  }
}
