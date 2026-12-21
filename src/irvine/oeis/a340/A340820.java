package irvine.oeis.a340;

import irvine.oeis.a307.A307868;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A340820 Decimal expansion of (1 + Product_{p prime} (1 - 2/(p*(p+1))))/2.
 * @author Gregory Morse
 */
public class A340820 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A340820() {
    super(0, new A307868().getCR().add(1).divide(2));
  }
}
