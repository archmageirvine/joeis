package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A235045 Fixed points of permutations A235041/A235042.
 * @author Gregory Morse
 */
public class A235045 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A235045() {
    super(1, 0, new A235041(), (n, v) -> v.equals(Z.valueOf(n)));
  }
}
