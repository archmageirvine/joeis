package irvine.oeis.a200;

import irvine.oeis.LambdaSequence;
import irvine.oeis.ModularWindowArray;

/**
 * A200471
 * @author Gregory Morse
 */
public class A200471 extends LambdaSequence {

  /** Construct the sequence. */
  public A200471() {
    super(1, n -> ModularWindowArray.count(7, Math.toIntExact(n + 1), 4));
  }
}
