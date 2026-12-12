package irvine.oeis.a045;

import irvine.oeis.FactorizationImageSequence;

/**
 * A045780 Least value with A045779(n) factorizations into distinct factors.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A045780 extends FactorizationImageSequence {

  /** Construct the sequence. */
  public A045780() {
    super(true, Mode.LEAST);
  }
}
