package irvine.oeis.a217;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A217657 Delete the initial digit in decimal representation of n.
 * @author Gregory Morse
 */
public class A217657 extends LambdaSequence {

  /** Construct the sequence. */
  public A217657() {
    super(0, n -> DigitEdits.dropFirst(Long.toString(n)));
  }
}
