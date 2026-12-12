package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200256
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200256 extends LambdaSequence {

  /** Construct the sequence. */
  public A200256() {
    super(1, n -> ModularWindowArray.count(7, Math.toIntExact(n + 1), 0));
  }
}
