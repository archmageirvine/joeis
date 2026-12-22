package irvine.oeis.a102;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A102759 Number of partitions of n-set in which number of blocks of size 2k is even (or zero) for every k.
 * @author Gregory Morse
 */
public class A102759 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A102759() {
    super(0, 1, Structure.SET, Multiplicity.ANY, Multiplicity.EVEN);
  }
}
