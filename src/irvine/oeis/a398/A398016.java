package irvine.oeis.a398;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A398016 Decimal expansion of Sum_{k&gt;=2, k in A030059} log(k) / k^2.
 * @author Gregory Morse
 */
public class A398016 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A398016() {
    super(0, new A398015().getCR().add(new A398014().getCR()).divide(2));
  }
}
