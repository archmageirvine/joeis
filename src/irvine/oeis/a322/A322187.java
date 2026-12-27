package irvine.oeis.a322;

import irvine.oeis.LambdaSequence;

/**
 * A322187 a(n) is the coefficient of x^n*y^n/n in log( Product_{n&gt;=1} 1/(1 - x^(2*n-1) - y^(2*n-1)) ), for n &gt;= 1.
 * @author Gregory Morse
 */
public class A322187 extends LambdaSequence {

  /** Construct the sequence. */
  public A322187() {
    super(1, n -> A322203.coefficient(n, 1, true));
  }
}
