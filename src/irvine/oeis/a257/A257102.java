package irvine.oeis.a257;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A257102 Decimal expansion of A, a constant related to one of Arnold's problems: measuring the randomness of modular arithmetic progressions.
 * @author Gregory Morse
 */
public class A257102 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A257102() {
    super(1, CR.ONE.divide(4).divide(CR.LOG2).add(CR.TWO.divide(3)));
  }
}
