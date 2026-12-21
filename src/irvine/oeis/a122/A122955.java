package irvine.oeis.a122;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A122955 Numbers k such that although the number of digits in 5^k is larger, the sum of the digits is less than that of the previous power of 5.
 * @author Gregory Morse
 */
public class A122955 extends FilterSequence {

  /** Construct the sequence. */
  public A122955() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10, Z.valueOf(5).pow(n))))
        .compareTo(Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10, Z.valueOf(5).pow(n
        .subtract(1)))))) > 0) && (Functions.DIGIT_SUM.z(10, Z.valueOf(5).pow(n))
        .compareTo(Functions.DIGIT_SUM.z(10, Z.valueOf(5).pow(n.subtract(1)))) < 0));
  }
}
