package irvine.oeis.a306;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A306439 Number of ways to write n as x*(3x+1)/2 + y*(3y+1)/2 + z*(3z+1) + 3w*(3w+1)/2, where x,y,z,w are nonnegative integers with x &lt;= y.
 * @author Gregory Morse
 */
public class A306439 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A306439() {
    super(0, 2, k -> k.multiply(k.multiply(3).add(1)).divide(2), k -> k.multiply(k.multiply(3).add(1)), k -> k.multiply(3).multiply(k.multiply(3).add(1)).divide(2));
  }
}
