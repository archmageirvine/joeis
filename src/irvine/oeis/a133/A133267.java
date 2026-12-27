package irvine.oeis.a133;

import irvine.oeis.Combiner;
import irvine.oeis.a006.A006575;
import irvine.oeis.a027.A027376;

/**
 * A133267 Number of Lyndon words on {1, 2, 3} with an even number of 1's.
 * @author Gregory Morse
 */
public class A133267 extends Combiner {

  /** Construct the sequence. */
  public A133267() {
    super(1, new A027376().skip(), new A006575(), SUBTRACT);
  }
}
