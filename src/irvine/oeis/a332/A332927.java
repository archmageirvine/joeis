package irvine.oeis.a332;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A332927 6*a(n) are the perimeters of distinct triangles with integer sides i &lt;= j &lt;= k, whose area equals 7 times their perimeter. Terms occurring more than once belong to different triangles.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A332927 extends FiniteSequence {

  /** Construct the sequence. */
  public A332927() {
    super(1, FINITE, InradiusTriangles.perimeters(7, 6));
  }
}
