package irvine.oeis.a331;

import irvine.oeis.LucasLehmerResidues;

/**
 * A331038 Residues of the Lucas-Lehmer primality test for M(127) = 2^127 - 1.
 * @author Gregory Morse
 */
public class A331038 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A331038() {
    super(127, 3);
  }
}
