package irvine.oeis.a155;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a196.A196564;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A155498 Number of odd digits in the concatenation of first n primes.
 * @author Gregory Morse
 */
public class A155498 extends PartialSumSequence {

  /** Construct the sequence. */
  public A155498() {
    super(1, new SimpleTransformSequence(1, new A000040(), new A196564()::a));
  }
}
