package irvine.oeis.a131;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A131526 Number of degree-n permutations such that number of cycles of size 2k is even (or zero) and number of cycles of size 2k-1 is odd (or zero), for every k.
 * @author Gregory Morse
 */
public class A131526 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A131526() {
    super(0, 1, Structure.CYCLE, Multiplicity.ODD, Multiplicity.EVEN);
  }
}
