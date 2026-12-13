package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200471 Number of 0..n arrays x(0..6) of 7 elements with each no smaller than the sum of its four previous neighbors modulo (n+1).
 * @author Gregory Morse
 */
public class A200471 extends LambdaSequence {

  /** Construct the sequence. */
  public A200471() {
    super(1, n -> ModularWindowArray.count(7, Math.toIntExact(n + 1), 4));
  }
}
