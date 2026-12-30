package irvine.oeis.a232;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A232325 Engel expansion of 1 to the base Pi.
 * @author Gregory Morse
 */
public class A232325 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A232325() {
    super(CR.PI, CR.ONE);
  }
}
