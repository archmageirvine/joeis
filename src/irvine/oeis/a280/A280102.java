package irvine.oeis.a280;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A280102 Engel expansion of e to the base Pi.
 * @author Gregory Morse
 */
public class A280102 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A280102() {
    super(CR.PI, CR.E);
  }
}
