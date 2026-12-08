package irvine.oeis.a354;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354151 Lengths of successive runs of primes in A090252.
 * @author Gregory Morse
 */
public class A354151 extends FilterSequence {

  /** Construct the sequence. */
  public A354151() {
    super(1, new SimpleTransformSequence(new DifferenceSequence(new A354164()), k -> k.subtract(1)), POSITIVE);
  }
}
