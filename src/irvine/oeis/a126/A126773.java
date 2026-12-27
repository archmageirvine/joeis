package irvine.oeis.a126;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A126773 a(n) = largest divisor of n which is coprime to the largest proper divisor of n. (a(1)=1.).
 * @author Gregory Morse
 */
public class A126773 extends LambdaSequence {

  /** Construct the sequence. */
  public A126773() {
    super(1, n -> {
      final long p = n == 1 ? 1 : Functions.LPF.l(n);
      return n == 1 || (n / p) % p == 0 ? Z.ONE : Z.valueOf(p);
    });
  }
}
