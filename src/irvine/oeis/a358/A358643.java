package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A358643 Decimal expansion of the smallest real solution of 2*x = 2 + log(4*x - 1).
 * @author Gregory Morse
 */
public class A358643 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A358643() {
    super(0, CR.ZERO, CR.valueOf(0.5),
      x -> x.multiply(2).subtract(2).exp().subtract(x.multiply(4)).add(1));
  }
}
