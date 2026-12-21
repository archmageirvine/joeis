package irvine.oeis.a184;

import irvine.math.z.Z;
import irvine.oeis.GenWythoffSequence;
import irvine.oeis.LambdaSequence;

/**
 * A184416 Upper s(n)-Wythoff sequence, where s(n)=floor[(n+2)/3].  Complement of A184415.
 * @author Gregory Morse
 */
public class A184416 extends GenWythoffSequence {

  /** Construct the sequence. */
  public A184416() {
    super(new LambdaSequence(1, n -> Z.valueOf(n / 3 + (n % 3 == 0 ? 0 : 1))), true);
  }
}
