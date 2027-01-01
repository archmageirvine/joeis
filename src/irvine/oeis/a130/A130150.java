package irvine.oeis.a130;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130150 Smallest prime with number of digits equal to n-th Fibonacci number.
 * @author Gregory Morse
 */
public class A130150 extends LambdaSequence {

  /** Construct the sequence. */
  public A130150() {
    super(2, n -> n <= 2 ? Z.TWO : new Fast().nextPrime(Z.TEN.pow(Functions.FIBONACCI.l(n) - 1)));
  }
}
