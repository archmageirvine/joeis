package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A106317 Numbers k such that the remainder of the harmonic residue of k when divided by k is k-1.
 * @author Gregory Morse
 */
public class A106317 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A106317() {
    super(1, 1, new A106316(), (n, k) -> k.equals(Z.valueOf(n - 1)));
  }
}
