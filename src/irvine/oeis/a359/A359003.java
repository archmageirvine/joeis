package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A359003 a(n) is the smallest n-gonal number whose sum of digits is n.
 * @author Gregory Morse
 */
public class A359003 extends LambdaSequence {

  /** Construct the sequence. */
  public A359003() {
    super(3, n -> {
      Z p = Z.ONE;
      Z diff = Z.valueOf(n - 1);
      while (Functions.DIGIT_SUM.l(p) != n) {
        p = p.add(diff);
        diff = diff.add(n - 2);
      }
      return p;
    });
  }
}
