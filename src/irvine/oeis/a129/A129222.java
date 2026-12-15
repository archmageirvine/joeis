package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129222 Residues of the Lucas - Lehmer primality test for M(17) = 131071.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129222 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129222() {
    super(17, 4);
  }
}
