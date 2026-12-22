package irvine.oeis.a095;

import irvine.oeis.recur.HolonomicRecurrence;

/**
 * A095922 Dimension of invariants of n-th tensor power of 5-dimensional irreducible representation of B_2.
 * @author Gregory Morse
 */
public class A095922 extends HolonomicRecurrence {

  /** Construct the sequence. */
  public A095922() {
    super(0, "[[0],[30,-45,15],[4,9,-13],[6,-3,-3],[12,7,1]]", "[1,0,1]", 0);
  }
}
