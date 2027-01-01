package irvine.oeis.a239;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A239237 Numbers n such that n^d_1 + n^d_2 + ... n^d_k is prime where d_i is the i-th digit in the decimal representation of n.
 * @author Gregory Morse
 */
public class A239237 extends FilterSequence {

  /** Construct the sequence. */
  public A239237() {
    super(1, new A000027(), k -> Predicates.DIGIT_CONTAINS_ZERO.is(k) && k.toString().chars().mapToObj(d -> k.pow(d - '0')).reduce(Z.ZERO, Z::add).isProbablePrime());
  }
}
