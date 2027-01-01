package irvine.oeis.a103;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A103476 Decimal expansion of second inflection point of x^(1/x).
 * @author Gregory Morse
 */
public class A103476 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A103476() {
    super(1, CR.FOUR, CR.FIVE,
      x -> x.log().subtract(1).square().add(x.multiply(x.log().multiply(2).subtract(3))));
  }
}
