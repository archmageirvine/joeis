package irvine.oeis;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;

/**
 * Successive residues of the Lucas-Lehmer test for a Mersenne number.
 * @author Gregory Morse
 */
public class LucasLehmerResidues extends FiniteSequence {

  private static List<Z> residues(final int p, final long start) {
    final Z modulus = Z.ONE.shiftLeft(p).subtract(1);
    final List<Z> terms = new ArrayList<>();
    Z s = Z.valueOf(start);
    terms.add(s);
    for (int k = 1; k <= p - 2; ++k) {
      s = s.square().subtract(2).mod(modulus);
      terms.add(s);
    }
    return terms;
  }

  /**
   * Construct the sequence.
   * @param p Mersenne exponent
   * @param start initial residue
   */
  public LucasLehmerResidues(final int p, final long start) {
    super(0, FINITE, residues(p, start));
  }
}
