package irvine.oeis.a329;

import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A329867 Runs-resistance minus cuts-resistance of the binary expansion of n.
 * @author Gregory Morse
 */
public class A329867 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A329867() {
    super(0, new A001477(), new BinaryWordResistance()::difference);
  }
}
