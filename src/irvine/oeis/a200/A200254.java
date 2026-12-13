package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200254 Number of 0..n arrays x(0..4) of 5 elements with each no smaller than the sum of its previous elements modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200254 extends LambdaSequence {

  /** Construct the sequence. */
  public A200254() {
    super(1, n -> ModularWindowArray.count(5, Math.toIntExact(n + 1), 0));
  }
}
