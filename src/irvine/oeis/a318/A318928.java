package irvine.oeis.a318;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryWordResistance;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A318928 Runs-resistance of binary representation of n.
 * @author Gregory Morse
 */
public class A318928 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A318928() {
    super(1, new A000027(), new BinaryWordResistance()::runs);
  }
}
