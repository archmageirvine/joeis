package irvine.oeis.a299;

import irvine.math.z.FactorialFractions;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A299199 In factorial base, any rational number has a terminating expansion; hence we can devise a self-inverse permutation of the rational numbers, say f, such that for any rational number q, the representations of q and of f(q) in factorial base are mirrored around the radix point and q and f(q) have the same sign; a(n) = f(1/n).
 * permutation of the rational numbers, say f, such that for any rational number q, the representations of q and of
 * f(q) in factorial base are mirrored around the radix point and q and f(q) have the same sign; a(n) = f(1/n).
 * @author Gregory Morse
 */
public class A299199 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A299199() {
    super(2, new A001477().skip(2), FactorialFractions::mirrorReciprocal);
  }
}
