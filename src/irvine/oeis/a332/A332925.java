package irvine.oeis.a332;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A332925 6*a(n) are the perimeters of distinct triangles with integer sides i &lt;= j &lt;= k, whose area equals 5 times their perimeter. Terms occurring more than once belong to different triangles.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A332925 extends FiniteSequence {

  /** Construct the sequence. */
  public A332925() {
    super(1, FINITE, InradiusTriangles.perimeters(5, 6));
  }
}
