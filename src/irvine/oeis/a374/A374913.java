package irvine.oeis.a374;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A374913 Numbers k such that k^(k + 1) == k + 1 (mod 2*k + 1).
 * @author Gregory Morse
 */
public class A374913 extends FilterSequence {

  /** Construct the sequence. */
  public A374913() {
    super(1, new A000027(), k -> k.modPow(k.add(1), k.multiply2().add(1)).equals(k.add(1)));
  }
}
