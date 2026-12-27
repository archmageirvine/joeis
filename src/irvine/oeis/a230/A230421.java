package irvine.oeis.a230;

import irvine.oeis.FactorialDescent;

/**
 * A230421 Triangle A230420 transposed.
 * @author Gregory Morse
 */
public class A230421 extends A230420 {

  /** Construct the sequence. */
  public A230421() {
    super(FactorialDescent.Statistic.COUNT, true);
  }
}
