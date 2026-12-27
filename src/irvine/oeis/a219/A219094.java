package irvine.oeis.a219;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a218.A218993;

/**
 * A219094 n/(b*c), where b/c is the least reduced fraction &gt; 1 using divisors b and c of n.
 * @author Gregory Morse
 */
public class A219094 extends LambdaSequence {

  /** Construct the sequence. */
  public A219094() {
    super(2, n -> {
      final Q r = A218993.leastRatio(n);
      return Z.valueOf(n).divide(r.num().multiply(r.den()));
    });
  }
}
