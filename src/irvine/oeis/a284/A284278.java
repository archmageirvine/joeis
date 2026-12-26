package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A284278 a(1)=2; for n &gt;= 1, if n+2 is prime then a(2*n+1) = 3*n + 2 and a(2*n) = n + 2, otherwise all terms are 2.
 * @author Gregory Morse
 */
public class A284278 extends LambdaSequence {

  /** Construct the sequence. */
  public A284278() {
    super(1, n -> {
      final long k = n / 2 + 2;
      return (n & 1) == 0 ? Z.valueOf(k) : Z.valueOf(n > 1 && Z.valueOf(k).isProbablePrime() ? n + 2 : 2);
    });
  }
}
