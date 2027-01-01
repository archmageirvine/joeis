package irvine.oeis.a224;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a210.A210516;

/**
 * A224183 Number of halving and tripling steps to reach the last number of the cycle in the Collatz (3x+1) problem for the negative integers (the initial term is not counted).
 * @author Gregory Morse
 */
public class A224183 extends LambdaSequence {

  /** Construct the sequence. */
  public A224183() {
    super(1, n -> A210516.steps(-n, 1, false));
  }
}
