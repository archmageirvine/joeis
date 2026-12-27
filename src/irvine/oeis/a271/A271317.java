package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.oeis.a019.A019532;

/**
 * A271317 Fibonacci(n) divides the n-th primorial.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A271317 extends A019532 {

  /** Construct the sequence. */
  public A271317() {
    super(12, Functions.PRIMORIAL_COUNT::z);
  }
}
