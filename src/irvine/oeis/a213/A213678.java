package irvine.oeis.a213;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a222.A222753;

/**
 * A213678 Number of terms k such that difference between halving and tripling steps in Collatz (3x+1) trajectory of k is n.
 * @author Gregory Morse
 */
public class A213678 extends PartialSumSequence {

  /** Construct the sequence. */
  public A213678() {
    super(0, new A222753());
  }
}
