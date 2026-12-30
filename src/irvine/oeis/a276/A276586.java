package irvine.oeis.a276;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.SquareAntidiagonalArray;

/**
 * A276586 Square array A(row,col) = Sum_{k=0..row} binomial(row,k)*A002110(col+k), read by descending antidiagonals as A(0,0), A(0,1), A(1,0), A(0,2), A(1,1), A(2,0), ...
 * @author Gregory Morse
 */
public class A276586 extends SquareAntidiagonalArray {

  /** Construct the sequence. */
  public A276586() {
    super(0, (n, k) -> {
      Z sum = Z.ZERO;
      for (int j = 0; j <= n; ++j) {
        sum = sum.add(Binomial.binomial(n, j).multiply(Functions.PRIMORIAL_COUNT.z(k + j)));
      }
      return sum;
    });
  }
}
