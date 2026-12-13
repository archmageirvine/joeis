package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A207101 Number of 0..n arrays x(0..3) of 4 elements with each no smaller than the sum of its two previous neighbors modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207101 extends LambdaSequence {

  /** Construct the sequence. */
  public A207101() {
    super(1, n -> ModularWindowArray.count(4, Math.toIntExact(n + 1), 2));
  }
}
