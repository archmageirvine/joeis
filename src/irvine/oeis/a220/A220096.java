package irvine.oeis.a220;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A220096 a(1)=0, n-1 if n is prime, else largest proper divisor of n.
 * @author Gregory Morse
 */
public class A220096 extends LambdaSequence {

  /** Construct the sequence. */
  public A220096() {
    super(1, n -> n == 1 ? Z.ZERO : Z.valueOf(Functions.LPF.l(n) == n ? n - 1 : n / Functions.LPF.l(n)));
  }
}
