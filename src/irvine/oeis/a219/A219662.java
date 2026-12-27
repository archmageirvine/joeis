package irvine.oeis.a219;

import irvine.oeis.FactorialDescent;

/**
 * A219662 Number of times an even number is encountered, when going from (n+1)!-1 to n!-1 using the iterative process described in A219652.
 * @author Gregory Morse
 */
public class A219662 extends A219661 {

  /** Construct the sequence. */
  public A219662() {
    super(FactorialDescent.Statistic.EVEN);
  }
}
