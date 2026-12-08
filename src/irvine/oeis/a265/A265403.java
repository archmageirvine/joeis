package irvine.oeis.a265;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A265403 Numbers m for which gcd{k=1..m-1} binomial(2*m, 2*k) = 2*m-1.
 * @author Gregory Morse
 */
public class A265403 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A265403() {
    super(1, 1, new A265388(), (n, g) -> g.equals(Z.valueOf(n).multiply2().subtract(1)));
  }
}
