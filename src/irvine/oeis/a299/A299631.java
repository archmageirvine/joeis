package irvine.oeis.a299;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A299631 Decimal expansion of e^(2*W(3/2)) = (9/4)/(W(3/2))^2, where W is the Lambert W function (or PowerLog); see Comments.
 * @author Gregory Morse
 */
public class A299631 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A299631() {
    super(1, new A299630().getCR().exp());
  }
}
