package irvine.oeis.a130;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A130335 Smallest k &gt; 0 such that gcd(n*(n+1)/2, (n+k)*(n+k+1)/2) = 1.
 * @author Gregory Morse
 */
public class A130335 extends LambdaSequence {

  /** Construct the sequence. */
  public A130335() {
    super(1, n -> {
      final Z t = Functions.TRIANGULAR.z(n);
      long k = 1;
      while (!Functions.TRIANGULAR.z(n + k).gcd(t).isOne()) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
