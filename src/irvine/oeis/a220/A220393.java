package irvine.oeis.a220;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A220393 A modified Engel expansion of Pi.
 * @author Gregory Morse
 */
public class A220393 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A220393() {
    super(3, CR.PI.subtract(CR.THREE));
  }
}
