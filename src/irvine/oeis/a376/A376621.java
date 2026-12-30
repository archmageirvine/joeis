package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A376621 Decimal expansion of a constant related to the asymptotics of A369557 and A376580.
 * @author Gregory Morse
 */
public class A376621 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A376621() {
    super(1, new A376660().getCR().pow(CR.TWO.sqrt()));
  }
}
