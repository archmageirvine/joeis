package irvine.oeis.a255;

import irvine.oeis.ComplementSequence;
import irvine.oeis.RecursiveRankPermutation;
import irvine.oeis.a256.A256450;

/**
 * A255565 a(0) = 0; for n &gt;= 1: if n = A255411(k) for some k, then a(n) = 2*a(k), otherwise, n = A256450(h) for some h, and a(n) = 1 + 2*a(h).
 * @author Gregory Morse
 */
public class A255565 extends RecursiveRankPermutation {

  /** Construct the sequence. */
  public A255565() {
    super(0, new ComplementSequence(0, new A256450()).skip(1), EVEN, ODD, Recurse.BOTH);
  }
}
