package irvine.oeis.a124;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124219 a(n)= m-th positive divisor of n, where phi(n) is number of positive integers which are &lt;= n and are coprime to n, d(n) is the number of positive divisors of n and m = d(n) if d(n)|phi(n), else m = phi(n) mod d(n).
 * @author Gregory Morse
 */
public class A124219 extends LambdaSequence {

  /** Construct the sequence. */
  public A124219() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d[(int) ((Functions.PHI.l(n) - 1) % d.length)];
    });
  }
}
