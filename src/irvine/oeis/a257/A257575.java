package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.oeis.cons.CertifiedDecimalExpansionSequence;
import irvine.oeis.cons.NestedRadical;

/**
 * A257575 Continued square root map applied to odd numbers 1,3,5,7,...
 * @author Gregory Morse
 */
public class A257575 extends CertifiedDecimalExpansionSequence {

  /** Construct the sequence. */
  public A257575() {
    super(new NestedRadical(k -> CR.valueOf(2L * k - 1)));
  }
}
