package irvine.oeis.a134;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A134741 Permutational numbers A134640 which are squares.
 * @author Gregory Morse
 */
public class A134741 extends FilterSequence {

  /** Construct the sequence. */
  public A134741() {
    super(1, new A000290(), n -> A134640.isPermutational(n));
  }
}
