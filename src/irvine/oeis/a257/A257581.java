package irvine.oeis.a257;

import irvine.oeis.a020.A020806;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257581 Continued square root map applied to the sequence (1,4,2,8,5,7) repeated (A020806).
 * @author Gregory Morse
 */
public class A257581 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257581() {
    super(new NestedRadical(new A020806()));
  }
}
