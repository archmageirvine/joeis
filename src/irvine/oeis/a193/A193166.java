package irvine.oeis.a193;

import irvine.oeis.SetDifferenceSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a073.A073485;

/**
 * A193166 Numbers that are not the product of consecutive primes.
 * @author Gregory Morse
 */
public class A193166 extends SetDifferenceSequence {

  /** Construct the sequence. */
  public A193166() {
    super(new A000027(), new A073485());
  }
}
