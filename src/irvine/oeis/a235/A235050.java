package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A235050 Squarefree numbers such that none of their prime factors share common 1-bits in the same bit-position of their binary representations.
 * @author Gregory Morse
 */
public class A235050 extends FilterSequence {

  /** Construct the sequence. */
  public A235050() {
    super(1, new A005117(), n -> n.equals(Z.ONE) || n.isProbablePrime() || (n.mod(8) == 2 && n.divide2().isProbablePrime()));
  }
}
