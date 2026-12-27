package irvine.oeis.a398;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398017 Decimal expansion of Sum_{k&gt;=1, k in A030229} log(k) / k^2.
 * @author Gregory Morse
 */
public class A398017 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398017() {
    super(0, new A398015().getCR().subtract(new A398014().getCR()).divide(2));
  }
}
