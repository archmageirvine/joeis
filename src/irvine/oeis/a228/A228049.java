package irvine.oeis.a228;

import irvine.math.cr.CR;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A228049 Decimal expansion of sum of reciprocals, column 3 of the natural number array, A185787.
 * @author Gregory Morse
 */
public class A228049 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A228049() {
    super(0, CR.HALF.add(CR.PI.multiply(2).divide(CR.valueOf(17).sqrt()).divide(CR.PI.multiply(CR.FIVE.subtract(CR.valueOf(17).sqrt())).divide(2).tan())));
  }
}
