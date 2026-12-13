package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A216299
 * @author Gregory Morse
 */
public class A216299 extends FilterSequence {

  /** Construct the sequence. */
  public A216299() {
    super(1, new A001477(), k -> k.multiply(10).add(1).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.multiply(10).add(1))
      && ExactPrimePredicate.is(k.multiply(10).add(3))
      && ExactPrimePredicate.is(k.multiply(10).add(7))
      && ExactPrimePredicate.is(k.multiply(10).add(9)));
  }
}
