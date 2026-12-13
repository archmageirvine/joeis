package irvine.oeis.a128;

import irvine.oeis.FibonacciResidueCycle.Row;
import irvine.oeis.FibonacciResidueCycle.Table;

/**
 * A128924 T(n,m) is the number of m's in the fundamental period of Fibonacci numbers mod n.
 * @author Gregory Morse
 */
public class A128924 extends Table {

  /** Construct the sequence. */
  public A128924() {
    super(Row.FREQUENCIES);
  }
}
