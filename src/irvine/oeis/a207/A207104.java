package irvine.oeis.a207;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A207104
 * @author Gregory Morse
 */
public class A207104 extends LambdaSequence {

  /** Construct the sequence. */
  public A207104() {
    super(1, n -> ModularWindowArray.count(7, Math.toIntExact(n + 1), 2));
  }
}
