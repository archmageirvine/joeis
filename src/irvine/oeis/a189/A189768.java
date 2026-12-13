package irvine.oeis.a189;

import irvine.oeis.FibonacciResidueCycle.Row;
import irvine.oeis.FibonacciResidueCycle.Table;

/**
 * A189768 Irregular triangle in which row n contains the set of residues of the sequence Fibonacci(i) mod n for i=0,1,2,....
 * @author Gregory Morse
 */
public class A189768 extends Table {

  /** Construct the sequence. */
  public A189768() {
    super(Row.RESIDUES);
  }
}
