package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.LambdaSequence;

/**
 * A184414 Upper s(n)-Wythoff sequence, where s(n)=floor[(n+1)/2].
 * @author Gregory Morse
 */
public class A184414 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184414() {
    super(new LambdaSequence(1, n -> Z.valueOf(n / 2 + n % 2)), true);
  }
}
