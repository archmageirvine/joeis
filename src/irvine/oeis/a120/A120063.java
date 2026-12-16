package irvine.oeis.a120;

import irvine.oeis.IntegerInradius;

/**
 * A120063 Shortest side c of all integer-sided triangles with sides a&lt;=b&lt;=c and inradius n.
 * @author Gregory Morse
 */
public class A120063 extends IntegerInradius {

  /** Construct the sequence. */
  public A120063() {
    super(Statistic.LONGEST);
  }
}
