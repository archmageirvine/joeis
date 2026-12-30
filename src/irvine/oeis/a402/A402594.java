package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A402594 a(n) = 1 if n is a composite number whose least prime factor appears with multiplicity 1, otherwise 0.
 * @author Gregory Morse
 */
public class A402594 extends LambdaSequence {

  /** Construct the sequence. */
  public A402594() {
    super(1, n -> {
      if (n < 4) {
        return Z.ZERO;
      }
      final long p = Functions.LPF.l(n);
      return p != n && (n / p) % p != 0 ? Z.ONE : Z.ZERO;
    });
  }
}
