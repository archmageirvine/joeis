package irvine.oeis.a130;

import irvine.oeis.RestrictedAssemblySequence;

/**
 * A130276 Number of degree-2n permutations such that number of cycles of size 2k-1 is even (or zero) for every k.
 * @author Gregory Morse
 */
public class A130276 extends RestrictedAssemblySequence {

  /** Construct the sequence. */
  public A130276() {
    super(0, 2, Structure.CYCLE, Multiplicity.EVEN, Multiplicity.ANY);
  }
}
