package irvine.oeis.a384;

import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A384528
 * @author Gregory Morse
 */
public class A384528 extends FilterSequence {

  /** Construct the sequence. */
  public A384528() {
    super(1, new A000027(), k -> ExactPrimePredicate.is(k)
      && ExactPrimePredicate.is(k.add(6))
      && ExactPrimePredicate.is(k.add(12))
      && ExactPrimePredicate.is(k.add(16))
      && ExactPrimePredicate.is(k.add(22))
      && ExactPrimePredicate.is(k.add(28)));
  }
}
