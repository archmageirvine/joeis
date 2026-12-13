package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200670 Number of 0..n arrays x(0..5) of 6 elements with each no smaller than the sum of its three previous neighbors modulo (n+1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200670 extends LambdaSequence {

  /** Construct the sequence. */
  public A200670() {
    super(1, n -> ModularWindowArray.count(6, Math.toIntExact(n + 1), 3));
  }
}
