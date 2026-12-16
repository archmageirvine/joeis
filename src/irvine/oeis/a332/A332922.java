package irvine.oeis.a332;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A332922 2*a(n) are the perimeters of distinct triangles with integer sides i &lt;= j &lt;= k, whose area equals 2 times their perimeter. Terms occurring more than once belong to different triangles.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A332922 extends FiniteSequence {

  /** Construct the sequence. */
  public A332922() {
    super(1, FINITE, InradiusTriangles.perimeters(2, 2));
  }
}
