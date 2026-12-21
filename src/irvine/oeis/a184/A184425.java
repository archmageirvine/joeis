package irvine.oeis.a184;

import irvine.oeis.GenWythoffSequence;
import irvine.oeis.a000.A000217;

/**
 * A184425 Lower s-Wythoff sequence, where s=A000217 (triangular numbers).  Complement of A184426.
 * @author Gregory Morse
 */
public class A184425 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184425() {
    super(new A000217().skip(), false);
  }
}
