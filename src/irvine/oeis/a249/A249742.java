package irvine.oeis.a249;

import irvine.oeis.a055.A055396;
import irvine.oeis.a078.A078898;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A249742 Inverse permutation to A249741.
 * @author Gregory Morse
 */
public class A249742 extends PairTransformSequence {

  /** Construct the sequence. */
  public A249742() {
    super(1, new A055396().skip(1), new A078898().skip(2),
      (n, x, y) -> x.add(y).square().subtract(x).subtract(y.multiply(3)).divide2().add(1));
  }
}
