package irvine.oeis.a368;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A368101 Numbers of which there is exactly one way to choose a different prime factor of each prime index.
 * @author Gregory Morse
 */
public class A368101 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A368101() {
    super(true, p -> PrimeIndexChoices.positions(p).equals(Z.ONE));
  }
}
