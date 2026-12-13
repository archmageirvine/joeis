package irvine.oeis.a027;

import irvine.oeis.OddUnimodularThetaSeries;

/**
 * A027824 If there were a unimodular 25-dimensional lattice with minimal norm 3, it would have this as its theta series. Unfortunately, no such lattice exists.
 * @author Gregory Morse
 */
public class A027824 extends OddUnimodularThetaSeries {

  /** Construct the sequence. */
  public A027824() {
    super(25, 3);
  }
}
