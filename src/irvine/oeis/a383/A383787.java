package irvine.oeis.a383;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A383787 Largest number obtainable by either keeping each decimal digit d in n or replacing it with 9-d.
 * @author Gregory Morse
 */
public class A383787 extends LambdaSequence {

  /** Construct the sequence. */
  public A383787() {
    super(1, n -> DigitEdits.edit(n, c -> Math.max(c, '0' + '9' - c)));
  }
}
