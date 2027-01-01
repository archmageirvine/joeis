package irvine.oeis.a134;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A134745 Numbers which are not permutational numbers A134640.
 * @author Gregory Morse
 */
public class A134745 extends FilterSequence {

  /** Construct the sequence. */
  public A134745() {
    super(1, new A000027(), n -> !A134640.isPermutational(n));
  }
}
