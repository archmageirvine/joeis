package irvine.oeis.a330;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330492 a(n) = sum of second differences of the sorted divisors of n.
 * @author Gregory Morse
 */
public class A330492 extends LambdaSequence {

  /** Construct the sequence. */
  public A330492() {
    super(2, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return Z.valueOf(n).subtract(d[d.length - 2]).subtract(d[1]).add(1);
    });
  }
}
