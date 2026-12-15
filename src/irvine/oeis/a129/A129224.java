package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129224 Residues of the Lucas - Lehmer primality test for M(23) = 8388607.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129224 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129224() {
    super(23, 4);
  }
}
