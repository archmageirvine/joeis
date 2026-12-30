package irvine.oeis.a220;

import irvine.math.cr.CR;
import irvine.oeis.cons.GeneralizedEngelSequence;

/**
 * A220395 A modified Engel expansion of log(2).
 * @author Gregory Morse
 */
public class A220395 extends GeneralizedEngelSequence {

  /** Construct the sequence. */
  public A220395() {
    super(0, CR.LOG2);
  }
}
