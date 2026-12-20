package irvine.oeis.a066;

import irvine.oeis.a001.A001927;
import irvine.oeis.gf.EgfSequence;

/**
 * A066303 Number of connected reduced partially ordered sets (posets) with n labeled elements.
 * @author Sean A. Irvine
 */
public class A066303 extends EgfSequence {

  /** Construct the sequence. */
  public A066303() {
    super(1, SQ.substitute(new A001927().s(), SQ.divide(SQ.x(), SQ.add(SQ.one(), SQ.x()))));
  }
}
