package irvine.oeis.a321;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A321453 Numbers that cannot be factored into two or more factors all having the same sum of prime indices.
 * @author Gregory Morse
 */
public class A321453 extends FilterSequence {

  /** Construct the sequence. */
  public A321453() {
    super(1, new A000027(), n -> EqualPrimeIndexWeight.maxLength(n).compareTo(Z.TWO) < 0);
  }
}
