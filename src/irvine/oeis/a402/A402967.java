package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402967 Sum of the greatest 3-smooth divisor of k that is a unitary divisor of n for integers k from 1 to n.
 * @author Gregory Morse
 */
public class A402967 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402967() {
    super(1, (p, e) -> {
      final Z q = p.pow(e);
      return p.compareTo(Z.FIVE) < 0 ? q.multiply2().subtract(1) : q;
    });
  }
}
