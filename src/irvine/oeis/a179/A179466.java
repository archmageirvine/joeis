package irvine.oeis.a179;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A179466 Coefficients of x+(x+1)^2+(x+2)^3+(x+3)^4+(x+4)^5+(x+5)^6+(x+6)^7+(x+7)^8, highest power first.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A179466 extends FiniteSequence {

  private static Z[] coefficients() {
    final Z[] row = new Z[9];
    for (int k = 0; k <= 8; ++k) {
      final int j = k;
      row[8 - k] = Integers.SINGLETON.sum(Math.max(1, k), 8, i -> Binomial.binomial(i, j).multiply(Z.valueOf(i - 1).pow(i - j)));
    }
    return row;
  }

  /** Construct the sequence. */
  public A179466() {
    super(1, FINITE, coefficients());
  }
}
