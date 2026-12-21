package irvine.oeis.a271;

import irvine.oeis.a065.A065418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271886 Decimal expansion of the constant D related to the conjectured asymptotic expression of the counting function of prime triples as D*n/log(n)^3.
 * @author Gregory Morse
 */
public class A271886 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271886() {
    super(1, new A065418().getCR().multiply(9).divide(2));
  }
}
