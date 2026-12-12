package irvine.oeis.a402;

import irvine.oeis.UnitSquareCosetRows;
import irvine.oeis.a000.A000027;

/**
 * A402418 Irregular triangle read by rows: Row n lists the minimal elements of cosets of (Z/nZ)*^2 in (Z/nZ)*, where (Z/nZ)* is the multiplicative group of integers modulo n and (Z/nZ)*^2 is the subgroup of squares.
 * @author Gregory Morse
 */
public class A402418 extends UnitSquareCosetRows {

  /** Construct the sequence. */
  public A402418() {
    super(1, new A000027());
  }
}
