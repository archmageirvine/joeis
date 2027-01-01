package irvine.oeis.a137;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137750 Number of distinct residues in the Fibonacci sequence mod the n-th prime.
 * @author Gregory Morse
 */
public class A137750 extends LambdaSequence {

  /**
   * Residues attained before the initial pair repeats.
   * @param modulus positive modulus
   * @param seed initial term, 0 for Fibonacci or 2 for Lucas
   * @return the set of residues
   */
  public static BitSet residues(final int modulus, final int seed) {
    final BitSet seen = new BitSet(modulus);
    int a = seed % modulus;
    int b = 1 % modulus;
    do {
      seen.set(a);
      final int c = a >= modulus - b ? a - (modulus - b) : a + b;
      a = b;
      b = c;
    } while (a != seed % modulus || b != 1 % modulus);
    return seen;
  }

  /** Construct the sequence. */
  public A137750() {
    super(1, n -> Z.valueOf(residues(Functions.PRIME.i(n), 0).cardinality()));
  }
}
