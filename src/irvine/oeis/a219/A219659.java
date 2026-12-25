package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A219659 Irregular table where row n (n &gt;= 0) starts with n, the next term is A219651(n), and the successive terms are obtained by repeatedly subtracting the sum of digits in the previous term's factorial expansion, until zero is reached, after which the next row starts with one larger n.
 * @author Gregory Morse
 */
public class A219659 extends Sequence0 {

  private long mRow = -1;
  private long mValue = -1;

  @Override
  public Z next() {
    if (mValue <= 0) {
      mValue = ++mRow;
    } else {
      mValue -= FactorialDigitArithmetic.sum(Z.valueOf(mValue));
    }
    return Z.valueOf(mValue);
  }
}
