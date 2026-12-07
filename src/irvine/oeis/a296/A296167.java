package irvine.oeis.a296;

import irvine.oeis.CarlitzCompositionTriangle;
import irvine.oeis.CarlitzCompositionTriangle.Mode;

/**
 * A296167 Triangle read by rows: T(n,k) is the number of circular compositions of n with length k such that no two adjacent parts are equal (1 &lt;= k &lt;= n).
 * adjacent parts are equal (1 &lt;= k &lt;= n).
 * @author Gregory Morse
 */
public class A296167 extends CarlitzCompositionTriangle {

  /** Construct the sequence. */
  public A296167() {
    super(Mode.NECKLACE);
  }
}
