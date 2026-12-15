package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129219 Residues of the Lucas - Lehmer primality test for M(7) = 127.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129219 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129219() {
    super(7, 4);
  }
}
