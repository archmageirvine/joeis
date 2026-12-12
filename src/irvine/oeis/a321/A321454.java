package irvine.oeis.a321;

import irvine.math.partition.EqualPrimeIndexWeight;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A321454 Numbers that can be factored into two or more factors all having the same sum of prime indices.
 * @author Gregory Morse
 */
public class A321454 extends FilterSequence {

  /** Construct the sequence. */
  public A321454() {
    super(1, new A000027(), n -> EqualPrimeIndexWeight.maxLength(n).compareTo(Z.TWO) >= 0);
  }
}
