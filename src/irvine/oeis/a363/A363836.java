package irvine.oeis.a363;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363836 a(n) = smallest number m such that digitsum(m^n) &lt; digitsum(m), or -1 if no such m exists.
 * @author Georg Fischer
 */
public class A363836 extends LambdaSequence {

  /** Construct the sequence. */
  public A363836() {
    super(2, n -> {
      Z m = Z.ONE;
      while (Functions.DIGIT_SUM.l(m.pow(n)) >= Functions.DIGIT_SUM.l(m)) {
        m = m.add(1);
      }
      return m;
    });
  }
}
