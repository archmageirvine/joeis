package irvine.oeis.a151;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a000.A000984;

/**
 * A151750 Numbers n such that gcd( binomial(2n,n), 3*5*7*11 ) = 1.
 * @author Georg Fischer
 */
public class A151750 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A151750() {
    super(1, 0, new A000984(), n -> n.gcd(Z.valueOf(3 * 5 * 7 * 11)).isOne());
  }
}
