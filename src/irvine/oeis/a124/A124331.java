package irvine.oeis.a124;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A124331 a(n) is the ((phi(n) mod d(n)) + 1)-th positive divisor of n, where phi(n) is number of positive integers which are &lt;= n and are coprime to n and d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A124331 extends LambdaSequence {

  /** Construct the sequence. */
  public A124331() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d[(int) ((Functions.PHI.l(n)) % d.length)];
    });
  }
}
