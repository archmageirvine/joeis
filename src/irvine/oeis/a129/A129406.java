package irvine.oeis.a129;

import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A129406 Expansion of L(3, chi3) in base 3, where L(s, chi3) is the Dirichlet L-function for the non-principal character modulo 3.
 * @author Gregory Morse
 */
public class A129406 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A129406() {
    super(0, new A129404().getCR(), 3);
  }
}
