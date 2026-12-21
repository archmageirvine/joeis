package irvine.oeis.a130;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A130223 Number of partitions of n-set in which number of blocks of size 2k-1 is odd (or zero) for every k.
 * @author Gregory Morse
 */
public class A130223 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A130223() {
    super(0, 1, Structure.SET, Multiplicity.ODD, Multiplicity.ANY);
  }
}
