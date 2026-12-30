package irvine.oeis.a117;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A117552 Largest partial sum of the increasingly ordered divisors of n, not exceeding n.
 * @author Gregory Morse
 */
public class A117552 extends LambdaSequence {

  /** Construct the sequence. */
  public A117552() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        final Z next = sum.add(d);
        if (next.compareTo(Z.valueOf(n)) > 0) {
          break;
        }
        sum = next;
      }
      return sum;
    });
  }
}
