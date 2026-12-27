package irvine.oeis.a048;

import java.util.TreeSet;

import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048255 Integers whose sum of divisors is 6^5 = 7776.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048255 extends FiniteSequence {

  /** Construct the sequence. */
  public A048255() {
    super(1, FINITE, new TreeSet<>(InverseSigma.inverseSigma(Z.valueOf(7776), 1)));
  }
}
