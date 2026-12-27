package irvine.oeis.a129;

import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.a002.A002110;

/**
 * A129912 Numbers that are products of distinct primorial numbers (see A002110).
 * @author Gregory Morse
 */
public class A129912 extends DistinctFactorProducts {

  /** Construct the sequence. */
  public A129912() {
    super(new A002110(), true);
  }
}
