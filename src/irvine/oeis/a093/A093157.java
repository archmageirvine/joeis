package irvine.oeis.a093;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A093157 Decimal expansion of inflection point of x^(1/x).
 * @author Gregory Morse
 */
public class A093157 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A093157() {
    super(0, CR.valueOf(0.5), CR.valueOf(0.625),
      x -> x.log().subtract(1).square().add(x.multiply(x.log().multiply(2).subtract(3))));
  }
}
