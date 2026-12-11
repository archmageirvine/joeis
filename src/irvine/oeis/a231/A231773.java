package irvine.oeis.a231;

import irvine.math.group.TotientPreimages;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A231773 Numbers k such that there are no numbers with k primitive roots.
 * @author Gregory Morse
 */
public class A231773 extends FilterSequence {

  /** Construct the sequence. */
  public A231773() {
    super(1, new A000027(), n -> TotientPreimages.withGeneratorCount(n).isEmpty());
  }
}
