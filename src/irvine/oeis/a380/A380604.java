package irvine.oeis.a380;

import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A380604 Numbers k such that there is no number i such that A046144(i) = 2*k.
 * @author Gregory Morse
 */
public class A380604 extends FilterSequence {

  /** Construct the sequence. */
  public A380604() {
    super(1, new A000027(), n -> TotientPreimages.withGeneratorCount(n.multiply2()).isEmpty());
  }
}
