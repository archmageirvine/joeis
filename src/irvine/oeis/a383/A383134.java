package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.BoundedLambdaArray;

/**
 * A383134 Array read by ascending antidiagonals: A(n,k) is the length of the arithmetic progression of only primes having difference n and first term prime(k).
 * @author Gregory Morse
 */
public class A383134 extends BoundedLambdaArray {

  /** Construct the sequence. */
  public A383134() {
    super(1, 1, 1, 1, (n, k) -> {
      Z p = Functions.PRIME.z(k);
      long count = 0;
      do {
        ++count;
        p = p.add(n);
      } while (p.isProbablePrime());
      return Z.valueOf(count);
    });
  }
}
