package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A207101
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A207101 extends LambdaSequence {

  /** Construct the sequence. */
  public A207101() {
    super(1, n -> ModularWindowArray.count(4, Math.toIntExact(n + 1), 2));
  }
}
