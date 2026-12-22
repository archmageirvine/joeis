package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.MultiplicativeSequence;

/**
 * A402958 Sum of the greatest square divisor of k that is a unitary divisor of n for integers k from 1 to n.
 * @author Gregory Morse
 */
public class A402958 extends MultiplicativeSequence {

  /** Construct the sequence. */
  public A402958() {
    super(1, (p, e) -> {
      final Z q = p.pow(e);
      return (e & 1) == 0 ? q.multiply2().subtract(1) : q;
    });
  }
}
