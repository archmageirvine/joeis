package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129220 Residues of the Lucas - Lehmer primality test for M(11) = 2047.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129220 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129220() {
    super(11, 4);
  }
}
