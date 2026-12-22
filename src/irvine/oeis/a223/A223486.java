package irvine.oeis.a223;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A223486 Lucas entry points: a(n) = least k such that n divides Lucas number L_k (=A000032(k), for k &gt;= 0), or -1 if there is no such k.
 * @author Gregory Morse
 */
public class A223486 extends LambdaSequence {

  /** Construct the sequence. */
  public A223486() {
    super(1, n -> FibonacciRecurrenceDivisibility.lucasZero(Z.valueOf(n)));
  }
}
