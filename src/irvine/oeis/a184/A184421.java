package irvine.oeis.a184;

import irvine.math.cr.CR;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.cons.IrrationalBeattySequence;

/**
 * A184421 Lower s-Wythoff sequence, where s=upper Wythoff sequence. Complement of A184422.
 * @author Gregory Morse
 */
public class A184421 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184421() {
    super(new IrrationalBeattySequence(1, CR.PHI.square()), false);
  }
}
