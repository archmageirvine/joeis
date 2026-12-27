package irvine.oeis.a189;

import irvine.oeis.ApollonianPacking;
import irvine.oeis.FilterSequence;

/**
 * A189227 Primes among the curvatures in the nickel-dime-quarter Apollonian circle packing A189226.
 * @author Gregory Morse
 */
public class A189227 extends FilterSequence {

  /** Construct the sequence. */
  public A189227() {
    super(1, new ApollonianPacking(1, ApollonianPacking.Order.DISTINCT, -11, 21, 24, 28), k -> k.abs().isProbablePrime());
  }
}
