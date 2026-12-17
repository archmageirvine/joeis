package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128446 Quotients A122000(p-1) / (2^p - 1), where p = prime(n) for n &gt; 1.
 * @author Georg Fischer, Gregory Morse
 */
public class A128446 extends LambdaSequence {

  /** Construct the sequence. */
  public A128446() {
    super(2, n -> {
      final Z t = Z.ONE.shiftLeft(Functions.PRIME.l(n) - 1);
      final Z m = t.subtract(1);
      return m.pow(m).add(1).divide(t).divide(t.multiply2().subtract(1));
    });
  }
}
