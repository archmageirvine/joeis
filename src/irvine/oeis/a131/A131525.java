package irvine.oeis.a131;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A131525 Number of degree-2n permutations such that number of cycles of size 2k is odd (or zero) and number of cycles of size 2k-1 is even (or zero), for every k.
 * @author Gregory Morse
 */
public class A131525 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A131525() {
    super(0, 2, Structure.CYCLE, Multiplicity.EVEN, Multiplicity.ODD);
  }
}
