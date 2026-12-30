package irvine.oeis.a117;

import irvine.oeis.PartialSumSequence;

/**
 * A117533 a(n) = Sum_{k=1..n} A117532(k).
 * @author Gregory Morse
 */
public class A117533 extends PartialSumSequence {

  /** Construct the sequence. */
  public A117533() {
    super(1, new A117532());
  }
}
