package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129221 Residues of the Lucas - Lehmer primality test for M(13) = 8191.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129221 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129221() {
    super(13, 4);
  }
}
