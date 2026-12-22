package irvine.oeis.a184;

import irvine.math.cr.CR;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.cons.IrrationalBeattySequence;

/**
 * A184420 Upper s-Wythoff sequence, where s=upper Wythoff sequence.  Complement of A184419.
 * @author Gregory Morse
 */
public class A184420 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184420() {
    super(new IrrationalBeattySequence(1, CR.PHI), true);
  }
}
