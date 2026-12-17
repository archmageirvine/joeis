package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a055.A055575;

/**
 * A337356 Numbers whose digit sum of their square is equal to their square root.
 * @author Georg Fischer
 */
public class A337356 extends FiniteSequence {

  /** Construct the sequence. */
  public A337356() {
    super(1, FINITE, new Z[0]);
    final A055575 roots = new A055575();
    Z t;
    while ((t = roots.next()) != null) {
      add(t.square());
    }
  }
}
