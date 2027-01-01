package irvine.oeis.a090;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A090370 Least m &gt; 3 such that gcd(n-1, m*n - 1) = m-1.
 * @author Gregory Morse
 */
public class A090370 extends LambdaSequence {

  /** Construct the sequence. */
  public A090370() {
    super(4, n -> {
      long d = 3;
      while ((n - 1) % d != 0) {
        ++d;
      }
      return Z.valueOf(d + 1);
    });
  }
}
