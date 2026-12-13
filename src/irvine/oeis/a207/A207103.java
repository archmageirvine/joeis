package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A207103
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207103 extends LambdaSequence {

  /** Construct the sequence. */
  public A207103() {
    super(1, n -> ModularWindowArray.count(6, Math.toIntExact(n + 1), 2));
  }
}
