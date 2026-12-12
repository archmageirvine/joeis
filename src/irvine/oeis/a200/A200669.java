package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200669
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200669 extends LambdaSequence {

  /** Construct the sequence. */
  public A200669() {
    super(1, n -> ModularWindowArray.count(5, Math.toIntExact(n + 1), 3));
  }
}
