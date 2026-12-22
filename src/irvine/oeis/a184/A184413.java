package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.LambdaSequence;

/**
 * A184413 Lower s(n)-Wythoff sequence, where s(n)=floor[(n+1)/2]; complement of A184414.
 * @author Gregory Morse
 */
public class A184413 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184413() {
    super(new LambdaSequence(1, n -> Z.valueOf(n / 2 + n % 2)), false);
  }
}
