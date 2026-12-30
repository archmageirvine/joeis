package irvine.oeis.a232;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A232326 Pierce expansion of 1 to the base Pi.
 * @author Gregory Morse
 */
public class A232326 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A232326() {
    super(CR.PI, CR.ONE.negate());
  }
}
