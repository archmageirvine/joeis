package irvine.oeis.a343;

import irvine.oeis.a065.A065418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A343480 Decimal expansion of 9 * Product_{p prime &gt;= 5} (1-3/p)/(1-1/p)^3.
 * @author Gregory Morse
 */
public class A343480 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A343480() {
    super(1, new A065418().getCR().multiply(9));
  }
}
