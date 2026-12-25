package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A244964 Number of distinct generalized pentagonal numbers dividing n.
 * @author Gregory Morse
 */
public class A244964 extends LambdaSequence {

  /** Construct the sequence. */
  public A244964() {
    super(1, n -> DivisorAggregate.sum(Z.valueOf(n), d -> Z.valueOf(Z.valueOf(24).multiply(d).add(Z.ONE).isSquare() ? 1 : 0)));
  }
}
