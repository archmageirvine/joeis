package irvine.oeis.a328;

import irvine.oeis.a326.A326500;
import irvine.oeis.triangle.CentralTermSequence;

/**
 * A328158 Number of colored integer partitions of 2n using all colors of an n-set such that each block of part i with multiplicity j has a pattern of i*j colors in (weakly) increasing order.
 * @author Gregory Morse
 */
public class A328158 extends CentralTermSequence {

  /** Construct the sequence. */
  public A328158() {
    super(0, new A326500());
  }
}
