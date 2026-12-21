package irvine.oeis.a397;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A397285 Row sums of A397284.
 * @author Gregory Morse
 */
public class A397285 extends LambdaSequence {

  /** Construct the sequence. */
  public A397285() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> Z.ONE.shiftLeft(k).multiply(Z.valueOf(n).subtract(k).multiply(2)
        .add(1).pow(Z.valueOf(n).subtract(k).subtract(1))).multiply(Functions.BINOMIAL.z(Z.valueOf(n),
        Z.valueOf(k)))));
  }
}
