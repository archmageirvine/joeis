package irvine.oeis.a299;

import irvine.math.z.FactorialFractions;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A299160 In factorial base, any rational number has a terminating expansion; hence we can devise a self-inverse permutation of the rational numbers, say f, such that for any rational number q, the representations of q and of f(q) in factorial base are mirrored around the radix point and q and f(q) have the same sign; a(n) = the denominator of f(n).
 * permutation of the rational numbers, say f, such that for any rational number q, the representations of q and of
 * f(q) in factorial base are mirrored around the radix point and q and f(q) have the same sign; a(n) = the
 * denominator of f(n).
 * @author Gregory Morse
 */
public class A299160 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A299160() {
    super(0, new A001477(), n -> FactorialFractions.mirrorInteger(n).den());
  }
}
