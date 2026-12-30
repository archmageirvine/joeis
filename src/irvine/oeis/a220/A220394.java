package irvine.oeis.a220;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A220394 A modified Engel expansion of exp(1).
 * @author Gregory Morse
 */
public class A220394 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A220394() {
    super(2, CR.E.subtract(CR.TWO));
  }
}
