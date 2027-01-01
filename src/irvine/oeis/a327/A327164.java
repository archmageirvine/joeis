package irvine.oeis.a327;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327164 Number of iterations of x -&gt; gcd(usigma(x),x) needed to reach a fixed point, where usigma is the sum of unitary divisors of n (A034448).
 * @author Gregory Morse
 */
public class A327164 extends LambdaSequence {

  /** Construct the sequence. */
  public A327164() {
    super(1, n -> {
      Z m = Z.valueOf(n);
      long cnt = 0;
      while (true) {
        final Z next = m.gcd(Functions.USIGMA1.z(m));
        if (next.equals(m)) {
          return Z.valueOf(cnt);
        }
        m = next;
        ++cnt;
      }
    });
  }
}
