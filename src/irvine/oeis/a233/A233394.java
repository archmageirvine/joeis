package irvine.oeis.a233;

import java.util.HashSet;

import irvine.math.z.Z;
import irvine.oeis.CompositionPartSequence;

/**
 * A233394 Sum of c-divisors of n.
 * @author Gregory Morse
 */
public class A233394 extends CompositionPartSequence {

  /** Construct the sequence. */
  public A233394() {
    super(1, 1, parts -> {
      final HashSet<Z> seen = new HashSet<>();
      Z sum = Z.ZERO;
      for (int i = 0; i < parts.length; ++i) {
        Z d = Z.ZERO;
        for (int j = i; j < parts.length; ++j) {
          d = d.multiply2().add(1).shiftLeft(parts[j] - 1);
          if (seen.add(d)) {
            sum = sum.add(d);
          }
        }
      }
      return sum;
    });
  }
}
