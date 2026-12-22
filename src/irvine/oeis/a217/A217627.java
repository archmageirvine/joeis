package irvine.oeis.a217;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a051.A051801;

/**
 * A217627 a(n) is the sum of the products of the nonzero digits of the numbers from 1 to n.
 * @author Gregory Morse
 */
public class A217627 extends PartialSumSequence {

  /** Construct the sequence. */
  public A217627() {
    super(1, new A051801().skip(1));
  }
}
