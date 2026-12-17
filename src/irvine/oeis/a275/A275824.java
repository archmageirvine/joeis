package irvine.oeis.a275;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A275824 Number of ways to write n as pen(x) + pen(y) + pen (z) + 2*pen(w), where x,y,z,w are nonnegative integers with x &lt;= y &lt;= z, and pen(k) denotes the pentagonal number k*(3*k-1)/2.
 * @author Gregory Morse
 */
public class A275824 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A275824() {
    super(0, 3, k -> k.multiply(k.multiply(3).subtract(1)).divide(2), k -> k.multiply(k.multiply(3).subtract(1)));
  }
}
