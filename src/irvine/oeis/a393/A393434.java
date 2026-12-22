package irvine.oeis.a393;

import irvine.math.z.Z;
import irvine.oeis.AbsoluteGreedySequence;

/**
 * A393434 a(0) = 0; thereafter a(n) is the least integer (in absolute value) not yet in the sequence such that the absolute difference between a(n-1) and a(n) is a factorial number k!, k &gt;= 1; in case of a tie, preference is given to the positive value.
 * @author Gregory Morse
 */
public class A393434 extends AbsoluteGreedySequence {

  /** Construct the sequence. */
  public A393434() {
    super(0, (u, v) -> isFactorial(u.subtract(v).abs()), 0);
  }

  private static boolean isFactorial(final Z n) {
    Z f = Z.ONE;
    long k = 1;
    while (f.compareTo(n) < 0) {
      f = f.multiply(++k);
    }
    return f.equals(n);
  }
}
