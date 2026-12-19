package irvine.oeis.a400;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a401.A401802;

/**
 * A400774 Numbers k such that there is no j with 1 &lt;= j &lt; k such that the product of digits of k is the sum of the product of digits of j and the product of digits of k-j.
 * @author Sean A. Irvine
 */
public class A400774 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A400774() {
    super(1, new A401802(), Z.NEG_ONE::equals);
  }
}
