package irvine.oeis.a376;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.a005.A005478;

/**
 * A376807 Products of distinct prime Fibonacci numbers.
 * @author Gregory Morse
 */
public class A376807 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A376807() {
    super(new A005478(), true);
  }
}
