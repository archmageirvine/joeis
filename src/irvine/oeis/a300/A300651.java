package irvine.oeis.a300;

import irvine.oeis.a054.A054345;

/**
 * A300651 Number of inequivalent sublattices of index n in hexagonal lattice, where two sublattices are considered equivalent if they are related by any rotation or reflection.
 * @author Gregory Morse
 */
public class A300651 extends A054345 {

  /** Construct the sequence. */
  public A300651() {
    super(1, 3, true);
  }
}
