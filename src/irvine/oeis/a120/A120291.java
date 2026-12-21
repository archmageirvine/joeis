package irvine.oeis.a120;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.oeis.LambdaSequence;

/**
 * A120291 Numerator of determinant of n X n matrix with elements M[i,j] = (1+Prime[i])/Prime[i] if i=j and 1 otherwise.
 * @author Gregory Morse
 */
public class A120291 extends LambdaSequence {

  /** Construct the sequence. */
  public A120291() {
    super(1, n ->
      new Q(Integers.SINGLETON.sum(1, n, k -> Functions.PRIME.z(k)).add(1), Integers.SINGLETON.product(1,
        n, k -> Functions.PRIME.z(k))).num());
  }
}
