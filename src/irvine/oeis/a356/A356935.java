package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.a026.A026424;
import irvine.oeis.closure.MultiplicativeClosureSequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356935 Numbers whose prime indices all have odd bigomega (number of prime factors with multiplicity). Products of primes indexed by elements of A026424. MM-numbers of finite multisets of finite odd-length multisets of positive integers.
 * @author Gregory Morse
 */
public class A356935 extends MultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A356935() {
    super(1, new SimpleTransformSequence(new A026424(), Functions.PRIME::z));
  }
}
