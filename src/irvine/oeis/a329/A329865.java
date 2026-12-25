package irvine.oeis.a329;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryWordResistance;

/**
 * A329865 Numbers whose binary expansion has the same runs-resistance as cuts-resistance.
 * @author Gregory Morse
 */
public class A329865 extends FilterSequence {

  private A329865(final BinaryWordResistance resistance) {
    super(1, new A001477(), n -> resistance.difference(n).isZero());
  }

  /** Construct the sequence. */
  public A329865() {
    this(new BinaryWordResistance());
  }
}
