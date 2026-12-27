package irvine.oeis.a048;

import java.util.TreeSet;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048256 Numbers whose sum of divisors is 6^6 = 46656.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048256 extends FiniteSequence {

  /** Construct the sequence. */
  public A048256() {
    super(1, FINITE, new TreeSet<>(InverseSigma.inverseSigma(Z.valueOf(46656), 1)));
  }
}
