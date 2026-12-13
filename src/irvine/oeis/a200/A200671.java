package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200671 Number of 0..n arrays x(0..6) of 7 elements with each no smaller than the sum of its three previous neighbors modulo (n+1).
 * @author Gregory Morse
 */
public class A200671 extends LambdaSequence {

  /** Construct the sequence. */
  public A200671() {
    super(1, n -> ModularWindowArray.count(7, Math.toIntExact(n + 1), 3));
  }
}
