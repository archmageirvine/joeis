package irvine.oeis.a027;

import irvine.oeis.OddUnimodularThetaSeries;

/**
 * A027825 If there were a unimodular 25-dimensional lattice with minimal norm 3, it would have this as the theta series of its shadow. Unfortunately, no such lattice exists.
 * @author Gregory Morse
 */
public class A027825 extends OddUnimodularThetaSeries {

  /** Construct the sequence. */
  public A027825() {
    super(25, 3, 3);
  }
}
