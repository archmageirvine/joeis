package irvine.oeis.a125;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A125258 Smallest prime divisor of n^4-n^2+1.
 * @author Gregory Morse
 */
public class A125258 extends LambdaSequence {

  /** Construct the sequence. */
  public A125258() {
    super(2, n -> {
      final Z t = Z.valueOf(n).square();
      return Functions.LPF.z(t.square().subtract(t).add(1));
    });
  }
}
