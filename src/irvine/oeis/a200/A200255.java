package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200255 Number of 0..n arrays x(0..5) of 6 elements with each no smaller than the sum of its previous elements modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200255 extends LambdaSequence {

  /** Construct the sequence. */
  public A200255() {
    super(1, n -> ModularWindowArray.count(6, Math.toIntExact(n + 1), 0));
  }
}
