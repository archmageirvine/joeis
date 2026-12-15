package irvine.oeis.a120;

import irvine.oeis.IntegerInradius;

/**
 * A120572 Smallest area of any triangle with integer sides a <= b <= c and inradius n.
 * @author Gregory Morse
 */
public class A120572 extends IntegerInradius {

  /** Construct the sequence. */
  public A120572() {
    super(Statistic.AREA);
  }
}
