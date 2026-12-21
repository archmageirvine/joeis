package irvine.oeis.a124;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A124756 Inverse binomial sum of compositions in standard order.
 * @author Gregory Morse
 */
public class A124756 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A124756() {
    super(0, 0, p -> {
      Z sum = Z.ZERO;
      for (int k = 0; k < p.length; ++k) {
        sum = sum.add(Binomial.binomial(p.length - 1, k).multiply((k & 1) == 0 ? p[k] : -p[k]));
      }
      return sum;
    });
  }
}
