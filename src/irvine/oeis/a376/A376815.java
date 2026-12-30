package irvine.oeis.a376;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376815 Decimal expansion of a constant related to the asymptotics of A376812.
 * @author Gregory Morse
 */
public class A376815 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A376815() {
    super(1, new A376660().getCR().square());
  }
}
