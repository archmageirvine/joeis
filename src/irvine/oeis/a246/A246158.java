package irvine.oeis.a246;

import irvine.oeis.FilterSequence;
import irvine.oeis.a091.A091242;

/**
 * A246158 Odious reducible polynomials over GF(2), coded in binary. (Polynomials with an odd number of nonzero terms that are reducible over GF(2)).
 * terms that are reducible over GF(2)).
 * @author Gregory Morse
 */
public class A246158 extends FilterSequence {

  /** Construct the sequence. */
  public A246158() {
    super(1, new A091242(), n -> (n.bitCount() & 1) != 0);
  }
}
