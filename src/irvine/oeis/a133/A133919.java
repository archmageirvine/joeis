package irvine.oeis.a133;

import irvine.math.cr.CR;
import irvine.oeis.cons.MonotoneRootSequence;

/**
 * A133919 Decimal expansion of the positive real inflection point of the tanhc function.
 * @author Gregory Morse
 */
public class A133919 extends MonotoneRootSequence {

  /** Construct the sequence. */
  public A133919() {
    super(0, CR.valueOf(0.875), CR.ONE,
      x -> x.add(x.square().multiply(x.tanh())).subtract(x.sinh().multiply(x.cosh())));
  }
}
