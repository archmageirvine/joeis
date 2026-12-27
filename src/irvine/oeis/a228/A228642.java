package irvine.oeis.a228;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A228642 Squares of primes mod 100.
 * @author Georg Fischer, Gregory Morse
 */
public class A228642 extends FiniteSequence {

  /** Construct the sequence. */
  public A228642() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> residues = new TreeSet<>();
    // Every reduced residue class contains primes; 2 and 5 are exceptional.
    for (int k = 1; k < 100; ++k) {
      if (k == 2 || k == 5 || Functions.GCD.i(k, 100) == 1) {
        residues.add(Z.valueOf(k * k % 100));
      }
    }
    for (final Z r : residues) {
      add(r);
    }
  }
}
