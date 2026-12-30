package irvine.oeis.a377;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377247 a(n) is the largest k such that the sum of the first k divisors of n is at most n.
 * @author Gregory Morse
 */
public class A377247 extends LambdaSequence {

  /** Construct the sequence. */
  public A377247() {
    super(1, n -> {
      Z sum = Z.ZERO;
      int k = 0;
      for (final Z d : Jaguar.factor(n).divisorsSorted()) {
        final Z next = sum.add(d);
        if (next.compareTo(Z.valueOf(n)) > 0) {
          break;
        }
        sum = next;
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
