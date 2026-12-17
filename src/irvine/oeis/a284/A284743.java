package irvine.oeis.a284;

import irvine.oeis.a001.A001422;
import irvine.oeis.a001.A001597;

/**
 * A284743 Positive numbers that are not the sum of (any number of) distinct perfect powers (A001597).
 * @author Georg Fischer
 */
public class A284743 extends A001422 {

  /** Construct the sequence. */
  public A284743() {
    super(new A001597());
  }
}
