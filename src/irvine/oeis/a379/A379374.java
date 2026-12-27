package irvine.oeis.a379;

import irvine.oeis.triangle.DivisorCompanionRows;

/**
 * A379374 Irregular triangle read by rows in which row n lists the divisors of n except the divisors "e" described in A005279.
 * @author Gregory Morse
 */
public class A379374 extends DivisorCompanionRows {

  /** Construct the sequence. */
  public A379374() {
    super(1, 1, n -> adjacentRatio(n, 1));
  }
}
