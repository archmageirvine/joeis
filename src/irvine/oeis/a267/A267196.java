package irvine.oeis.a267;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A267196 Labeled graded semiorders.
 * @author Gregory Morse
 */
public class A267196 extends LambdaSequence {

  /** Construct the sequence. */
  public A267196() {
    super(0, n ->
      Integers.SINGLETON.sum(1, n, k -> Functions.FACTORIAL.z(k)
        .multiply(Functions.FIBONACCI.z(Z.valueOf(k).subtract(1)))
        .multiply(Functions.STIRLING2.z(Z.valueOf(n), Z.valueOf(k)))).add(1));
  }
}
