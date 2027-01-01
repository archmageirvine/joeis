package irvine.oeis.a145;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A145645 Numbers k such that (binary weight of k)/(length of binary representation of k) equals 1/3.
 * @author Gregory Morse
 */
public class A145645 extends FilterSequence {

  /** Construct the sequence. */
  public A145645() {
    super(1, new A000027(), n -> 3 * n.bitCount() == n.bitLength());
  }
}
