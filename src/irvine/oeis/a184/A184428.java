package irvine.oeis.a184;

import irvine.oeis.GenWythoffSequence;
import irvine.oeis.a000.A000290;

/**
 * A184428 Upper s-Wythoff sequence of A000290 (the squares).  Complement of A184427.
 * @author Gregory Morse
 */
public class A184428 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184428() {
    super(new A000290().skip(), true);
  }
}
