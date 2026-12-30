package irvine.oeis.a244;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A244075 Numbers of nonprime digits between successive single-digit primes in the decimal expansion of e (A001113).
 * @author Gregory Morse
 */
public class A244075 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A244075() {
    super(1, new DifferenceSequence(new FilterPositionSequence(1, 1, new A001113(), FilterSequence.PRIME)), t -> t.subtract(1));
  }
}
