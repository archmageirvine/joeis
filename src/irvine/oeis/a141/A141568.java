package irvine.oeis.a141;

import irvine.oeis.DirectSequence;
import irvine.oeis.a018.A018252;

/**
 * A141568 Bases and exponents in the prime decomposition of n replaced by nonprimes with these indices.
 * @author Gregory Morse
 */
public class A141568 extends A141566 {

  /** Construct the sequence. */
  public A141568() {
    super(DirectSequence.create(1, new A018252())::a);
  }
}
