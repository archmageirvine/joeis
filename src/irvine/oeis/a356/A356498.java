package irvine.oeis.a356;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A356498
 * @author Gregory Morse
 */
public class A356498 extends FilterSequence {

  /** Construct the sequence. */
  public A356498() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.multiply(100).add(11)));
  }
}
