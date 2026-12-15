package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129226 Residues of the Lucas - Lehmer primality test for M(31) = 2147483647.
 * @author Gregory Morse
 */
public class A129226 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129226() {
    super(31, 4);
  }
}
