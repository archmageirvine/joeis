package irvine.oeis.a220;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A220396 A modified Engel expansion of the Euler-Mascheroni constant gamma.
 * @author Gregory Morse
 */
public class A220396 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A220396() {
    super(0, CR.GAMMA);
  }
}
