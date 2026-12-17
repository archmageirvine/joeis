package irvine.oeis.a191;

import irvine.oeis.triangle.IntegralQuotients;

/**
 * A191973 Irregular triangle read by rows: row n consists of n and the positive integers m where m-n divides m*n.
 * @author Gregory Morse
 */
public class A191973 extends IntegralQuotients {

  /** Construct the sequence. */
  public A191973() {
    super(true);
  }
}
