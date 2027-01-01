package irvine.oeis.a379;

import irvine.oeis.a085.A085851;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A379043 Decimal expansion of log(A085851).
 * @author Gregory Morse
 */
public class A379043 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A379043() {
    super(0, new A085851().getCR().log());
  }
}
