package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A322907 Entry points for the 3-Fibonacci numbers A006190.
 * @author Gregory Morse
 */
public class A322907 extends LambdaSequence {

  /** Construct the sequence. */
  public A322907() {
    super(1, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(3, Z.valueOf(n)));
  }
}
