package irvine.oeis.a392;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A392466 a(1) = 1; for n &gt; 1, a(n) = (n-1)*(n-2)^(A000120(n-1) - 1).
 * @author Gregory Morse
 */
public class A392466 extends LambdaSequence {

  /** Construct the sequence. */
  public A392466() {
    super(1, n ->
      (Z.valueOf(n).compareTo(Z.TWO) <= 0) ? Z.ONE : Z.valueOf(n).subtract(1).multiply(Z.valueOf(n)
        .subtract(2).pow(Functions.DIGIT_SUM.z(2, Z.valueOf(n).subtract(1)).subtract(1))));
  }
}
