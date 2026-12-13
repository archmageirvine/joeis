package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200256 Number of 0..n arrays x(0..6) of 7 elements with each no smaller than the sum of its previous elements modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200256 extends LambdaSequence {

  /** Construct the sequence. */
  public A200256() {
    super(1, n -> ModularWindowArray.count(7, Math.toIntExact(n + 1), 0));
  }
}
