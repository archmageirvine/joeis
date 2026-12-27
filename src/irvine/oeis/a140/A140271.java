package irvine.oeis.a140;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A140271 Least divisor of n that is &gt; sqrt(n), with a(1) = 1.
 * @author Gregory Morse
 */
public class A140271 extends LambdaSequence {

  /** Construct the sequence. */
  public A140271() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d.length == 1 ? Z.ONE : d[(d.length + 1) / 2];
    });
  }
}
