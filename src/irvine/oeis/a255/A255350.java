package irvine.oeis.a255;

import irvine.oeis.SymmetricSumRepresentations;

/**
 * A255350 Number of ways to write n as a*(2a-1)+ b*(2b-1) + c*(2c+1) + d*(2d+1), where a,b,c,d are nonnegative integers with a &lt;= b and c &lt;= d.
 * @author Gregory Morse
 */
public class A255350 extends SymmetricSumRepresentations {

  /** Construct the sequence. */
  public A255350() {
    super(0, k -> k.multiply(k.multiply(2).subtract(1)), k -> k.multiply(k.multiply(2).add(1)));
  }
}
