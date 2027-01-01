package irvine.oeis.a297;

import java.util.TreeSet;

import irvine.math.z.InverseEuler;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002202;

/**
 * A297475 Numbers k such that phi(x) = k for more than one value of x, and the smallest such x divides the largest.
 * @author Gregory Morse
 */
public class A297475 extends FilterSequence {

  /** Construct the sequence. */
  public A297475() {
    super(1, new A002202(), t -> {
      final TreeSet<Z> preimages = InverseEuler.inversePhi(t);
      return preimages.size() > 1 && preimages.last().mod(preimages.first()).isZero();
    });
  }
}
