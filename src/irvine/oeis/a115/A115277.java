package irvine.oeis.a115;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A115277 Number of partitions of {1,...,n} into blocks such that no even sized block is repeated.
 * @author Gregory Morse
 */
public class A115277 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A115277() {
    super(0, 1, Structure.SET, Multiplicity.ANY, Multiplicity.SINGLE);
  }
}
