package irvine.oeis.a372;

import irvine.oeis.FilterSequence;
import irvine.oeis.a319.A319928;

/**
 * A372755 Terms of A319928 that are congruent to 4 modulo 8: Numbers k == 4 (mod 8) such that there is no other m such that (Z/mZ)* is isomorphic to (Z/kZ)*, where (Z/kZ)* is the multiplicative group of integers modulo k.
 * @author Gregory Morse
 */
public class A372755 extends FilterSequence {

  /** Construct the sequence. */
  public A372755() {
    super(new A319928(), n -> n.mod(8) == 4);
  }
}
