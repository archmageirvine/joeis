package irvine.oeis.a210;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A210251 Residues modulo 100 of odd squares.
 * @author Georg Fischer, Gregory Morse
 */
public class A210251 extends FiniteSequence {

  /** Construct the sequence. */
  public A210251() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> residues = new TreeSet<>();
    for (int k = 1; k < 100; k += 2) {
      residues.add(Z.valueOf(k * k % 100));
    }
    for (final Z r : residues) {
      add(r);
    }
  }
}
