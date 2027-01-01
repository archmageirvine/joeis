package irvine.oeis.a141;

import irvine.oeis.DirectSequence;

/**
 * A141567 Bases and exponents in the prime decomposition of n replaced by nonprimes with these indices.
 * @author Gregory Morse
 */
public class A141567 extends A141566 {

  /** Construct the sequence. */
  public A141567() {
    super(DirectSequence.create(1, new A141468())::a);
  }
}
