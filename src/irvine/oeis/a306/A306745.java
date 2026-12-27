package irvine.oeis.a306;

import irvine.oeis.a318.A318256;
import irvine.oeis.transform.AffineSubsequence;

/**
 * A306745 Even bisection of A318256.
 * @author Gregory Morse
 */
public class A306745 extends AffineSubsequence {

  /** Construct the sequence. */
  public A306745() {
    super(0, new A318256(), 2, 0);
  }
}
