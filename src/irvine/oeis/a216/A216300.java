package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A216300 Numbers k such that 10k+3 is composite but 10k+1, 10k+7, 10k+9 are all prime.
 * @author Gregory Morse
 */
public class A216300 extends FilterSequence {

  /** Construct the sequence. */
  public A216300() {
    super(1, new A001477(), k -> k.multiply(10).add(3).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.multiply(10).add(3))
      && ExactPrimePredicate.is(k.multiply(10).add(1))
      && ExactPrimePredicate.is(k.multiply(10).add(7))
      && ExactPrimePredicate.is(k.multiply(10).add(9)));
  }
}
