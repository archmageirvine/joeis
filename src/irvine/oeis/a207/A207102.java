package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A207102 Number of 0..n arrays x(0..4) of 5 elements with each no smaller than the sum of its two previous neighbors modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207102 extends LambdaSequence {

  /** Construct the sequence. */
  public A207102() {
    super(1, n -> ModularWindowArray.count(5, Math.toIntExact(n + 1), 2));
  }
}
