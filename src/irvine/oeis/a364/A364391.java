package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364391 a(n) = n - (largest nontrivial divisor of n, or 0 if there is none).
 * @author Gregory Morse
 */
public class A364391 extends LambdaSequence {

  /** Construct the sequence. */
  public A364391() {
    super(1, n -> {
      final long d = n / Functions.LPF.l(n);
      return Z.valueOf(d > 1 ? n - d : n);
    });
  }
}
