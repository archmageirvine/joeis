package irvine.oeis.a045;

import irvine.oeis.FactorizationImageSequence;

/**
 * A045783 Least value with A045782(n) factorizations.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A045783 extends FactorizationImageSequence {

  /** Construct the sequence. */
  public A045783() {
    super(false, Mode.LEAST);
  }
}
