package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129225 Residues of the Lucas - Lehmer primality test for M(29) = 536870911.
 * @author Gregory Morse
 */
public class A129225 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129225() {
    super(29, 4);
  }
}
