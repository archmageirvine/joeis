package irvine.oeis.a048;

import java.util.TreeSet;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048254 Numbers whose sum of divisors is 6^4 = 1296.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048254 extends FiniteSequence {

  /** Construct the sequence. */
  public A048254() {
    super(1, FINITE, new TreeSet<>(InverseSigma.inverseSigma(Z.valueOf(1296), 1)));
  }
}
