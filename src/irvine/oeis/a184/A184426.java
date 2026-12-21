package irvine.oeis.a184;

import irvine.oeis.GenWythoffSequence;
import irvine.oeis.a000.A000217;

/**
 * A184426 Upper s-Wythoff sequence, where s=A000217 (triangular numbers).  Complement of A184425.
 * @author Gregory Morse
 */
public class A184426 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184426() {
    super(new A000217().skip(), true);
  }
}
