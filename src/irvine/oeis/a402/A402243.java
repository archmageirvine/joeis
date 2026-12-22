package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402243 Sum of divisors of n that are terms in A252895.
 * @author Gregory Morse
 */
public class A402243 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402243() {
    super(1, (p, e) -> {
      final Z p4 = p.pow(4);
      final Z q = p4.pow(e / 4);
      final Z sum = q.multiply(p4).subtract(1).divide(p4.subtract(1)).multiply(p.add(1));
      return e % 4 == 0 ? sum.subtract(q.multiply(p)) : sum;
    });
  }
}
