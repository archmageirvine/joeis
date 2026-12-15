package irvine.oeis.a129;

import irvine.oeis.LucasLehmerResidues;

/**
 * A129223 Residues of the Lucas - Lehmer primality test for M(19) = 524287.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A129223 extends LucasLehmerResidues {

  /** Construct the sequence. */
  public A129223() {
    super(19, 4);
  }
}
