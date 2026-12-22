package irvine.oeis.a130;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A130221 Number of partitions of n-set in which number of blocks of size 2k is odd (or zero) for every k.
 * @author Gregory Morse
 */
public class A130221 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A130221() {
    super(0, 1, Structure.SET, Multiplicity.ANY, Multiplicity.ODD);
  }
}
