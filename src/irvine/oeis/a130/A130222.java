package irvine.oeis.a130;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A130222 Number of partitions of 2n-set in which number of blocks of size 2k-1 is even (or zero) for every k.
 * @author Gregory Morse
 */
public class A130222 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A130222() {
    super(0, 2, Structure.SET, Multiplicity.EVEN, Multiplicity.ANY);
  }
}
