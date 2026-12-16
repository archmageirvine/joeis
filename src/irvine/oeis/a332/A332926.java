package irvine.oeis.a332;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A332926 2*a(n) are the perimeters of distinct triangles with integer sides i &lt;= j &lt;= k, whose area equals 6 times their perimeter. Terms occurring more than once belong to different triangles.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A332926 extends FiniteSequence {

  /** Construct the sequence. */
  public A332926() {
    super(1, FINITE, InradiusTriangles.perimeters(6, 2));
  }
}
