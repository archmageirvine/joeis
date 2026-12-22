package irvine.oeis.a089;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089048 Number of ways of writing n as a sum of exactly 3 powers of 2.
 * @author Gregory Morse
 */
public class A089048 extends LambdaSequence {

  /** Construct the sequence. */
  public A089048() {
    super(0, n ->
      (Z.valueOf(n).compareTo(Z.THREE) < 0) ? Z.ZERO : Z.ONE.subtract(Z.valueOf(n).mod(Z.TWO))
        .multiply(Z.ONE
        .subtract(Z.valueOf(Z.valueOf(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count()).mod(Z.TWO))).add(1).multiply(new Q(1, 4).multiply(Z.valueOf(n).toString(2).chars().filter(_digit -> _digit == Character.forDigit(1, 2)).count()).floor().equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
