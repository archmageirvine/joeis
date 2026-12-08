package irvine.oeis.a327;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a091.A091732;

/**
 * A327572 Partial sums of an infinitary analog of Euler's phi function: a(n) = Sum_{k=1..n} iphi(k), where iphi is A091732.
 * A091732.
 * @author Gregory Morse
 */
public class A327572 extends PartialSumSequence {

  /** Construct the sequence. */
  public A327572() {
    super(1, new A091732());
  }
}
