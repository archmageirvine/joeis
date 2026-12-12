package irvine.oeis.a402;

import irvine.oeis.UnitSquareCosetRows;
import irvine.oeis.a102.A102476;

/**
 * A402419 Irregular triangle read by rows: Row n lists the minimal elements of cosets of (Z/NZ)*^2 in (Z/NZ)*, where N = A102476(n), (Z/NZ)* is the multiplicative group of integers modulo N and (Z/NZ)*^2 is the subgroup of squares.
 * @author Gregory Morse
 */
public class A402419 extends UnitSquareCosetRows {

  /** Construct the sequence. */
  public A402419() {
    super(0, new A102476());
  }
}
