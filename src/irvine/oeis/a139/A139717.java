package irvine.oeis.a139;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A139717 If k is the smallest divisor of n that is &gt;= sqrt(n) then a(n) = k^2 - n.
 * @author Gregory Morse
 */
public class A139717 extends LambdaSequence {

  /** Construct the sequence. */
  public A139717() {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      return d[d.length / 2].square().subtract(n);
    });
  }
}
