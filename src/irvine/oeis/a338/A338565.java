package irvine.oeis.a338;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.transform.DirichletInverseFunction;

/**
 * A338565 Number of ordered factorizations of n into decimal palindromes &gt; 1.
 * @author Gregory Morse
 */
public class A338565 extends DirichletInverseFunction {

  /** Construct the sequence. */
  public A338565() {
    super(n -> Predicates.PALINDROME.is(n) ? Z.NEG_ONE : Z.ZERO);
  }
}
