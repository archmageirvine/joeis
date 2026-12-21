package irvine.oeis.a399;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A399109 Sum of the cubes of the coefficients of (x + y + 2*z)^n.
 * @author Gregory Morse
 */
public class A399109 extends LambdaSequence {

  /** Construct the sequence. */
  public A399109() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, r -> Functions.BINOMIAL.z(Z.valueOf(n), Z.valueOf(r)).pow(3)
        .multiply(Integers.SINGLETON.sum(0, r, k -> Functions.BINOMIAL.z(Z.valueOf(r), Z.valueOf(k))
        .pow(3).multiply(Z.EIGHT.pow(k))))));
  }
}
