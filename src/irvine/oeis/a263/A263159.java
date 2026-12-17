package irvine.oeis.a263;

import irvine.oeis.array.DecrementPaths;

/**
 * A263159 Number A(n,k) of lattice paths starting at {n}^k and ending when k or any component equals 0, using steps that decrement one or more components by one; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A263159 extends DecrementPaths {

  /** Construct the sequence. */
  public A263159() {
    super(true);
  }
}
