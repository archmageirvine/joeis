package irvine.oeis.a144;

import java.util.TreeSet;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A144770 Numbers with sum of divisors = 2880.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A144770 extends FiniteSequence {

  /** Construct the sequence. */
  public A144770() {
    super(1, FINITE, new TreeSet<>(InverseSigma.inverseSigma(Z.valueOf(2880), 1)));
  }
}
