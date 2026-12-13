package irvine.oeis.a161;

import irvine.oeis.FibonacciResidueCycle.Row;
import irvine.oeis.FibonacciResidueCycle.Table;

/**
 * A161553 Table which contains in row n the fundamental Pisano period of the Fibonacci sequence (mod n).
 * @author Gregory Morse
 */
public class A161553 extends Table {

  /** Construct the sequence. */
  public A161553() {
    super(Row.PERIOD);
  }
}
