package irvine.oeis.a284;

import irvine.oeis.a104.A104691;
import irvine.oeis.cons.DecimalExpansionSequence;
import irvine.oeis.cons.GuardedContinuedFractionSequence;

/**
 * A284155 Continued fraction expansion of A104691: ePi, digits of e and Pi interleaved.
 * @author Gregory Morse
 */
public class A284155 extends GuardedContinuedFractionSequence {

  /** Construct the sequence. */
  public A284155() {
    super(0, DecimalExpansionSequence.create(new A104691()).getCR().multiply(10));
  }
}
