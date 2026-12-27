package irvine.oeis.a322;

import irvine.oeis.LambdaSequence;

/**
 * A322207 a(n) = coefficient of x^(3*n)*y^n/n in Sum_{n&gt;=1} -log(1 - (x^n + y^n)).
 * @author Gregory Morse
 */
public class A322207 extends LambdaSequence {

  /** Construct the sequence. */
  public A322207() {
    super(1, n -> A322203.coefficient(n, 3, false));
  }
}
