package irvine.oeis.a307;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307706 Number of unitary divisors of n that are smaller than sqrt((sqrt(2) - 1)*n).
 * @author Gregory Morse
 */
public class A307706 extends LambdaSequence {

  /** Construct the sequence. */
  public A307706() {
    super(1, n -> {
      final Z bound = Z.valueOf(n).square().multiply2();
      long cnt = 0;
      for (final Z d : Jaguar.factor(n).makeUnitary().divisors()) {
        if (d.square().add(n).square().compareTo(bound) < 0) {
          ++cnt;
        }
      }
      return Z.valueOf(cnt);
    });
  }
}
