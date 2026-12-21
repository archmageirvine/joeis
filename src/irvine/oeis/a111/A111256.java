package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111256 a(n) = If Prime[n+2]+Prime[n]+1 is prime then Prime[n+2]+Prime[n]+1 else Prime[n+1]+Prime[n]+1.
 * @author Gregory Morse
 */
public class A111256 extends LambdaSequence {

  /** Construct the sequence. */
  public A111256() {
    super(1, n ->
      Functions.PRIME.z(Z.valueOf(n).add(2)).add(Functions.PRIME.z(n))
        .add(1).isProbablePrime() ? Functions.PRIME.z(Z.valueOf(n).add(2)).add(Functions.PRIME.z(n))
        .add(1) : Functions.PRIME.z(Z.valueOf(n).add(1)).add(Functions.PRIME.z(n)).add(1));
  }
}
