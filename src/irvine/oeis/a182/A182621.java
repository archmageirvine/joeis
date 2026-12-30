package irvine.oeis.a182;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A182621 a(n) is the concatenation of the binary numbers that are the divisors of n written in base 2.
 * @author Gregory Morse
 */
public class A182621 extends LambdaSequence {

  /** Construct the sequence. */
  public A182621() {
    super(1, n -> {
      final StringBuilder sb = new StringBuilder();
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        sb.append(d.toString(2));
      }
      return new Z(sb.toString());
    });
  }
}
