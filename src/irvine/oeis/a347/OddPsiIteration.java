package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Iteration of Dedekind psi on the odd part.
 * @author Gregory Morse
 */
final class OddPsiIteration {

  private OddPsiIteration() { }

  static Z powerOfTwo(final Z start, final boolean exponent) {
    long steps = 0;
    Z n = start;
    while (n.bitCount() != 1) {
      // For each odd prime p, the odd part of p+1 is smaller than p.
      // Thus the odd part strictly decreases at every nonterminal step.
      n = Functions.DEDEKIND_PSI.z(n.shiftRight(n.getLowestSetBit()));
      ++steps;
    }
    return Z.valueOf(exponent ? n.bitLength() - 1 : steps);
  }
}
