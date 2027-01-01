package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A365478 In the Collatz problem, largest value in the trajectory of n in the 3x+1 function (denoted by T(x) in the literature, and defined as T(x) = (3x+1)/2 if x is odd, T(x) = x/2 if x is even), or -1 if the trajectory is divergent.
 * @author Gregory Morse
 */
public class A365478 extends LambdaSequence {

  /** Construct the sequence. */
  public A365478() {
    super(1, n -> {
      Z x = Z.valueOf(n);
      Z max = x;
      while (!x.isOne()) {
        x = x.isEven() ? x.divide2() : Functions.COLLATZ.z(x).divide2();
        max = max.max(x);
      }
      return max;
    });
  }
}
