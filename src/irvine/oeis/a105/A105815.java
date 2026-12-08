package irvine.oeis.a105;

import irvine.oeis.a001.A001358;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A105815 Decimal expansion of the semiprime nested radical.
 * @author Gregory Morse
 */
public class A105815 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A105815() {
    super(new NestedRadical(new A001358()));
  }
}
