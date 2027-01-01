package irvine.oeis.a384;

import irvine.oeis.a165.A165430;

/**
 * A384244 Triangle in which the n-th row gives the numbers k from 1 to n such that the greatest common unitary divisor of k and n is 1.
 * @author Gregory Morse
 */
public class A384244 extends A384046 {

  /** Construct the sequence. */
  public A384244() {
    super(new A165430());
  }
}
