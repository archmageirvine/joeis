package irvine.oeis.a240;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A240775 The six values n in each interval [i*840, (i+1)*840), where i &gt;= 0, for which Mordell's formulas do NOT provide a three-Egyptian-fraction solution for 4/n.
 * @author Georg Fischer, Gregory Morse
 */
public class A240775 extends FiniteSequence {

  /** Construct the sequence. */
  public A240775() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> residues = new TreeSet<>();
    for (int k = 1; k < 840; ++k) {
      if (Functions.GCD.i(k, 840) == 1) {
        residues.add(Z.valueOf((long) k * k % 840));
      }
    }
    for (final Z r : residues) {
      add(r);
    }
  }
}
