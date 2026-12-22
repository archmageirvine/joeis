package irvine.oeis.a127;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A127250 Sequence consisting of 1,3 or 5 with 3's occurring at the odious indices given by A091855 and 5's occurring at twice these odious indices.
 * @author Gregory Morse
 */
public class A127250 extends LambdaSequence {

  /** Construct the sequence. */
  public A127250() {
    super(0, n ->
      Z.valueOf(Z.valueOf(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1,
        2)).count()).isOdd() ? (Functions.VALUATION.z(Z.valueOf(n),
        Z.TWO).isEven() ? Z.THREE : Z.FIVE) : Z.ONE);
  }
}
