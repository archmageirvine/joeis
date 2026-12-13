package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200253
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200253 extends LambdaSequence {

  /** Construct the sequence. */
  public A200253() {
    super(1, n -> ModularWindowArray.count(4, Math.toIntExact(n + 1), 0));
  }
}
