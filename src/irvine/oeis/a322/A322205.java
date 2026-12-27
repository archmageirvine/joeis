package irvine.oeis.a322;

import irvine.oeis.LambdaSequence;

/**
 * A322205 a(n) = coefficient of x^(2*n)*y^n/n in Sum_{n&gt;=1} -log(1 - (x^n + y^n)) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A322205 extends LambdaSequence {

  /** Construct the sequence. */
  public A322205() {
    super(1, n -> A322203.coefficient(n, 2, false));
  }
}
