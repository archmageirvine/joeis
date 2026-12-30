package irvine.oeis.a220;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A220397 A modified Engel expansion of sqrt(2).
 * @author Gregory Morse
 */
public class A220397 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A220397() {
    super(1, CR.SQRT2.subtract(CR.ONE));
  }
}
