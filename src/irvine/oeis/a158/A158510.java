package irvine.oeis.a158;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A158510 Generalized Fibonacci numbers Fib(n + 0.5) rounded to an integer.
 * @author Gregory Morse
 */
public class A158510 extends LambdaSequence {

  /** Construct the sequence. */
  public A158510() {
    super(0, n -> CR.PHI.pow(n).multiply(CR.PHI.sqrt()).divide(CR.FIVE.sqrt()).round());
  }
}
