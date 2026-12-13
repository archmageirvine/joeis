package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A207103 Number of 0..n arrays x(0..5) of 6 elements with each no smaller than the sum of its two previous neighbors modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207103 extends LambdaSequence {

  /** Construct the sequence. */
  public A207103() {
    super(1, n -> ModularWindowArray.count(6, Math.toIntExact(n + 1), 2));
  }
}
