package irvine.oeis.a184;

import irvine.math.cr.CR;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.cons.IrrationalBeattySequence;

/**
 * A184419 Lower s-Wythoff sequence, where s=lower Wythoff sequence.  Complement of A184420.
 * @author Gregory Morse
 */
public class A184419 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184419() {
    super(new IrrationalBeattySequence(1, CR.PHI), false);
  }
}
