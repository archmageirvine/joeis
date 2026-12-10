package irvine.oeis.a399;

import irvine.oeis.a085.A085984;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A399992 Decimal expansion of the unique root in (0,1) of x*arctanh(x) = 1.
 * @author Sean A. Irvine
 */
public class A399992 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A399992() {
    super(0, new A085984().getCR().inverse());
  }
}
