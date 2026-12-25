package irvine.oeis.a367;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A367227 Numbers m whose prime indices have no nonnegative linear combination equal to bigomega(m).
 * @author Gregory Morse
 */
public class A367227 extends FilterSequence {

  /** Construct the sequence. */
  public A367227() {
    super(1, new A000027(), n -> !A367226.hasCombination(n));
  }
}
