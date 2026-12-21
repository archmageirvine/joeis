package irvine.oeis.a351;

import irvine.oeis.a065.A065418;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A351909 Decimal expansion of coefficient for prime quadruples in arithmetic progression: (3/4) * Product_{p &gt; 3} 1 - (3p-1)/(p-1)^3.
 * @author Gregory Morse
 */
public class A351909 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A351909() {
    super(0, new A065418().getCR().multiply(3).divide(4));
  }
}
