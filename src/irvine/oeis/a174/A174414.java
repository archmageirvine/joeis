package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A174414 a(n) is the smallest natural number k such that the concatenation (n+k)||k is a prime number.
 * @author Gregory Morse
 */
public class A174414 extends LambdaSequence {

  /** Construct the sequence. */
  public A174414() {
    super(1, n -> {
      long k = 0;
      do {
        ++k;
      } while (!new Z(Long.toString(n + k) + k).isProbablePrime());
      return Z.valueOf(k);
    });
  }
}
