package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200254
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200254 extends LambdaSequence {

  /** Construct the sequence. */
  public A200254() {
    super(1, n -> ModularWindowArray.count(5, Math.toIntExact(n + 1), 0));
  }
}
