package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257574 Continued square root map applied to the sequence of positive even numbers, (2, 4, 6, 8, ...).
 * @author Gregory Morse
 */
public class A257574 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257574() {
    super(new NestedRadical(k -> CR.valueOf(2L * k)));
  }
}
