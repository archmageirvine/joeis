package irvine.oeis.a184;

import irvine.math.cr.CR;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.cons.IrrationalBeattySequence;

/**
 * A184422 Upper s-Wythoff sequence, where s=upper Wythoff sequence. Complement of A184421.
 * @author Gregory Morse
 */
public class A184422 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184422() {
    super(new IrrationalBeattySequence(1, CR.PHI.square()), true);
  }
}
