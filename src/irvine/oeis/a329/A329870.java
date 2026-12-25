package irvine.oeis.a329;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329870 Runs-resistance of the binary expansion of n without the first digit.
 * @author Gregory Morse
 */
public class A329870 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329870() {
    super(2, new A000027().skip(), new BinaryWordResistance()::runsWithoutLeadingDigit);
  }
}
