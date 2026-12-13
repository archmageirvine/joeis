package irvine.oeis.a216;

import irvine.math.z.Z;
import irvine.oeis.ExactPrimePredicate;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A216303 Numbers k such that 10k+1 and 10k+3 are prime but 10k+7 and 10k+9 are composite.
 * @author Gregory Morse
 */
public class A216303 extends FilterSequence {

  /** Construct the sequence. */
  public A216303() {
    super(1, new A001477(), k -> ExactPrimePredicate.is(k.multiply(10).add(1))
      && ExactPrimePredicate.is(k.multiply(10).add(3))
      && k.multiply(10).add(7).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.multiply(10).add(7))
      && k.multiply(10).add(9).compareTo(Z.ONE) > 0 && !ExactPrimePredicate.is(k.multiply(10).add(9)));
  }
}
