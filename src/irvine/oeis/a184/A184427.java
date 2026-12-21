package irvine.oeis.a184;

import irvine.oeis.GenWythoffSequence;
import irvine.oeis.a000.A000290;

/**
 * A184427 Lower s-Wythoff sequence of A000290 (the squares).  Complement of A184428.
 * @author Gregory Morse
 */
public class A184427 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184427() {
    super(new A000290().skip(), false);
  }
}
